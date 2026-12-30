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

package org.dokchess.engine;

import org.dokchess.domain.Move;
import org.dokchess.domain.Position;
import org.dokchess.rules.ChessRules;
import org.dokchess.rules.DefaultChessRules;
import org.junit.Test;

/**
 * Test startet eine Berechnung. Zieht dann aber nach 500ms.
 */
public class DefaultEngineCancelTest {

    @Test
    public void moveAfter500ms() throws InterruptedException {

        ChessRules rules = new DefaultChessRules();
        DefaultEngine engine = new DefaultEngine(rules);

        Position start = new Position();
        engine.setupPieces(start);

        engine.determineYourMove();
        Thread.sleep(500);

        Move move = rules.getLegalMoves(start).iterator().next();
        engine.performMove(move);

        Thread.sleep(1000);
    }
}
