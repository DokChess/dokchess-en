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

package org.dokchess.textui.xboard;

import org.dokchess.domain.Move;
import org.dokchess.domain.Position;
import org.dokchess.engine.Engine;
import rx.Observable;
import rx.subjects.ReplaySubject;

/**
 * Einfache Implementierung des Engine-Interfaces fuer Testzwecke.
 */
public class MockEngine implements Engine {

    private Move move;

    public MockEngine() {
    }

    /**
     * Erzeugt eine Engine, die beim Ermitteln genau diesen Zug liefert.
     *
     * @param move der zu spielende Zug.
     */
    public MockEngine(Move move) {
        this.move = move;
    }


    @Override
    public void setupPieces(Position position) {
    }

    @Override
    public Observable<Move> determineYourMove() {

        ReplaySubject<Move> subject = ReplaySubject.create();
        if (move != null) {
            subject.onNext(move);
        }
        subject.onCompleted();

        return subject;
    }

    @Override
    public void performMove(Move move) {
    }

    @Override
    public void close() {
    }
}
