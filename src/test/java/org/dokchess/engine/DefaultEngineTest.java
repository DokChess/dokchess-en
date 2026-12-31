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
import org.dokchess.opening.polyglot.PolyglotOpeningBook;
import org.dokchess.rules.ChessRules;
import org.dokchess.rules.DefaultChessRules;
import org.junit.Assert;
import org.junit.Test;
import rx.Observable;

import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.RejectedExecutionException;

/**
 * Einfache Tests, eher Richtung Smoke-Test ...
 */
public class DefaultEngineTest {

    @Test
    public void withoutOpeningLibrary() {

        ChessRules rules = new DefaultChessRules();
        DefaultEngine engine = new DefaultEngine(rules);

        Position start = new Position();
        engine.setupPieces(start);

        Observable<Move> observable = engine.determineYourMove();
        Assert.assertNotNull(observable);
    }

    @Test
    public void withOpeningLibrary() throws IOException {

        InputStream is = getClass().getClassLoader().getResourceAsStream(
                "org/dokchess/opening/polyglot/GiuocoPiano.bin");
        PolyglotOpeningBook book = new PolyglotOpeningBook(is);
        is.close();

        ChessRules rules = new DefaultChessRules();
        DefaultEngine engine = new DefaultEngine(rules, book);

        Position start = new Position();
        engine.setupPieces(start);

        Observable<Move> observable = engine.determineYourMove();
        Assert.assertNotNull(observable);
    }

    /**
     * A thread pool which is still running after close() keeps the application from exiting.
     */
    @Test(expected = RejectedExecutionException.class)
    public void closeShutsDownSearchThreadPool() {

        DefaultEngine engine = new DefaultEngine(new DefaultChessRules());
        engine.determineYourMove();

        engine.close();

        engine.determineYourMove();
    }
}
