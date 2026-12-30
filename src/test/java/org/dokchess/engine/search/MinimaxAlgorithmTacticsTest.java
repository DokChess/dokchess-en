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

package org.dokchess.engine.search;

import org.dokchess.domain.Move;
import org.dokchess.domain.Position;
import org.dokchess.engine.eval.StandardMaterialEvaluation;
import org.dokchess.rules.DefaultChessRules;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import static org.dokchess.domain.Squares.*;

/**
 * Tests fuer verschiedene taktische Elemente im Schach.
 *
 * @author StefanZ
 */
public class MinimaxAlgorithmTacticsTest {

    private MinimaxAlgorithm algorithm;

    @Before
    public void setup() {
        algorithm = new MinimaxAlgorithm();
        algorithm.setEvaluation(new StandardMaterialEvaluation());
        algorithm.setChessRules(new DefaultChessRules());
    }

    @Test
    /**
     * Beispiel, wo der weisse Koenig durch einen Laeufer aufgespiesst wird.
     * Er gewinnt so die Dame.
     *
     * Quelle des Beispiels: Wikipedia.
     * http://de.wikipedia.org/wiki/Spie%c3%9f_(Schach)
     */
    public void bishopSkewer() {
        algorithm.setDepth(4);

        Position position = new Position(
                "8/3qkb2/8/8/4KB2/5Q2/8/8 b - - 0 1");
        Move move = algorithm.determineBestMove(position);

        Assert.assertEquals(f7, move.getFrom());
        Assert.assertEquals(d5, move.getTo());
    }

    @Test
    /**
     * Weiss gewinnt durch eine Gabel mit einem Bauern einen Turm.
     *
     * Quelle des Beispiels: Wikipedia.
     * http://de.wikipedia.org/wiki/Gabel_(Schach)
     */
    public void pawnFork() {
        algorithm.setDepth(4);

        Position position = new Position(
                "8/5k2/2r1r3/8/3P4/6P1/5PK1/8 w - - 0 1");
        Move move = algorithm.determineBestMove(position);

        Assert.assertEquals(d4, move.getFrom());
        Assert.assertEquals(d5, move.getTo());

    }
}
