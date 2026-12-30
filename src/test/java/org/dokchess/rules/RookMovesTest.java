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
package org.dokchess.rules;


import org.dokchess.domain.*;
import org.junit.Assert;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.dokchess.domain.Squares.*;

public class RookMovesTest {

    private static final Piece WHITE_ROOK = new Piece(PieceType.ROOK,
            Colour.WHITE);

    @Test
    public void singleRookInCorner() {

        {
            Position whiteRookA1 = new Position("8/8/8/8/8/8/8/R7 w - - 0 1");

            RookMoves rookMoves = new RookMoves();
            List<Move> moves = new ArrayList<Move>();

            rookMoves.addMoveCandidates(a1, whiteRookA1, moves);

            Assert.assertEquals(14, moves.size());
            for (Move move : moves) {
                Assert.assertEquals(a1, move.getFrom());
            }
            Square[] targets = {b1, c1, d1, e1, f1, g1, h1, a2, a3, a4, a5, a6,
                    a7, a8};
            for (Square target : targets) {
                Move toTest = new Move(WHITE_ROOK, a1, target);
                Assert.assertTrue(moves.contains(toTest));
            }
        }

        {
            Position whiteRookH8 = new Position("7R/8/8/8/8/8/8/8 w - - 0 1");

            RookMoves rookMoves = new RookMoves();
            List<Move> moves = new ArrayList<Move>();

            rookMoves.addMoveCandidates(h8, whiteRookH8, moves);
            Assert.assertEquals(14, moves.size());

            for (Move move : moves) {
                Assert.assertEquals(h8, move.getFrom());
            }
            Square[] targets = {h1, h2, h3, h4, h5, h6, h6, a8, b8, c8, d8, e8,
                    f8, g8};
            for (Square target : targets) {
                Move toTest = new Move(WHITE_ROOK, h8, target);
                Assert.assertTrue(moves.contains(toTest));
            }
        }
    }

    @Test
    public void singleRookInCentre() {

        {
            Position whiteRookOnD5 = new Position(
                    "8/8/8/3R4/8/8/8/8 w - - 0 1");

            RookMoves rookMoves = new RookMoves();
            List<Move> moves = new ArrayList<Move>();

            rookMoves.addMoveCandidates(d5, whiteRookOnD5, moves);

            Assert.assertEquals(14, moves.size());

            for (Move move : moves) {
                Assert.assertEquals(d5, move.getFrom());
            }
            Square[] targets = {a5, b5, c5, e5, f5, g5, h5, d1, d2, d3, d4, d6,
                    d7, d8};
            for (Square target : targets) {
                Move toTest = new Move(WHITE_ROOK, d5, target);
                Assert.assertTrue(toTest.toString(), moves.contains(toTest));
            }
        }
    }

    @Test
    public void singleRookCaptures() {

        Position whiteRookCapturesTwoPieces = new Position(
                "8/3q4/8/8/8/Q2R2bb/8/3N4 w - - 0 1");

        RookMoves rookMoves = new RookMoves();
        List<Move> moves = new ArrayList<Move>();

        rookMoves.addMoveCandidates(d3, whiteRookCapturesTwoPieces,
                moves);

        Assert.assertEquals(10, moves.size());
        for (Move move : moves) {
            Assert.assertEquals(d3, move.getFrom());
        }

        Move captureBlackQueen = new Move(WHITE_ROOK, d3, d7, true);
        Move captureBlackBishop = new Move(WHITE_ROOK, d3, g3, true);

        Assert.assertTrue(captureBlackQueen.toString(),
                moves.contains(captureBlackQueen));
        Assert.assertTrue(captureBlackBishop.toString(),
                moves.contains(captureBlackBishop));

    }

}
