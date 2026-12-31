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

/**
 * Tests fuer Matt im Minimax-Algorithmus
 */
public class MinimaxAlgorithmCheckmateTest {

    private MinimaxAlgorithm algorithm;

    @Before
    public void setup() {
        algorithm = new MinimaxAlgorithm();
        algorithm.setEvaluation(new StandardMaterialEvaluation());
        algorithm.setChessRules(new DefaultChessRules());
    }

    /**
     * Matt in einem Zug (Schaefermatt). Siegzug fuer weiss: Dame h5xf7
     */
    @Test
    public void scholarsMate() {

        algorithm.setDepth(2);

        Position position = new Position(
                "r1bqkb1r/pppp1ppp/2n2n2/4p2Q/2B1P3/8/PPPP1PPP/RNB1K1NR w KQkq - 0 1");
        Move move = algorithm.determineBestMove(position);

        Assert.assertEquals("Q h5xf7", move.toString());
    }

    /**
     * White must not capture the knight on a4, otherwise Black mates in two:
     * 1. Qxa4 Qe1+ 2. Rxe1 Rxe1#. The mate occurs on the fourth half-move,
     * which is exactly the maximum search depth configured for this test.
     */
    @Test
    public void avoidsMateAtMaximumDepth() {

        algorithm.setDepth(4);

        Position position = new Position(
                "4r1k1/4qppp/8/8/n7/8/5PPP/Q2R2K1 w - - 0 1");
        Move move = algorithm.determineBestMove(position);

        Assert.assertNotEquals("Q a1xa4", move.toString());
    }
}
