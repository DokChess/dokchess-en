/*
 * Copyright (c) 2010-2016 Stefan Zoerner
 * This file is part of DokChess.
 *
 * DokChess is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * DokChess is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with DokChess.  If not, see <http://www.gnu.org/licenses/>.
 */

package org.dokchess.textui.integration;

import org.dokchess.engine.DefaultEngine;
import org.dokchess.engine.Engine;
import org.dokchess.rules.ChessRules;
import org.dokchess.rules.DefaultChessRules;
import org.dokchess.textui.xboard.XBoard;
import org.junit.Assert;
import org.junit.Test;

import java.io.IOException;
import java.io.PipedReader;
import java.io.PipedWriter;
import java.io.StringWriter;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/**
 * Start the XBoard-protocol incl. engine. Move and wait for an answer.
 *
 * @author stefanz
 */
public class XBoardIntegTest {

    @Test
    public void letsStartToPlay() throws IOException, InterruptedException {

        final StringWriter writer = new StringWriter();

        final XBoard xBoard = new XBoard();
        xBoard.setOutput(writer);
        ChessRules rulez = new DefaultChessRules();
        Engine engine = new DefaultEngine(rulez);

        xBoard.setEngine(engine);
        xBoard.setChessRules(rulez);

        // The input stays open until the engine has answered,
        // because the end of input cancels a running search.
        PipedWriter gui = new PipedWriter();
        xBoard.setInput(new PipedReader(gui));

        Thread game = new Thread(new Runnable() {
            @Override
            public void run() {
                xBoard.play();
            }
        });
        game.start();

        gui.write("xboard\nprotover 2\ne2e4\n");
        gui.flush();

        Pattern answer = Pattern.compile("^move ", Pattern.MULTILINE);
        long deadline = System.nanoTime() + TimeUnit.MINUTES.toNanos(1);
        boolean answered = false;
        while (!answered && System.nanoTime() < deadline) {
            Thread.sleep(100);
            synchronized (writer) {
                answered = answer.matcher(writer.toString()).find();
            }
        }

        gui.write("quit\n");
        gui.close();
        game.join(TimeUnit.SECONDS.toMillis(10));

        Assert.assertTrue(answered);
    }
}
