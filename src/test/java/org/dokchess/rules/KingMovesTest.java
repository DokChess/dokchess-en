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

public class KingMovesTest {

    private static final Piece WHITE_KING = new Piece(PieceType.KING,
            Colour.WHITE);

    @Test
    public void kingInCorner() {

        {
            Position whiteKingA1 = new Position("8/8/8/8/8/8/8/K7 w - - 0 1");

            KingMoves kingMoves = new KingMoves();
            List<Move> moves = new ArrayList<Move>();

            kingMoves.addMoveCandidates(a1, whiteKingA1, moves);

            Assert.assertEquals(3, moves.size());
            for (Move move : moves) {
                Assert.assertEquals(a1, move.getFrom());
            }
            Square[] targets = {a2, b2, b1};
            for (Square target : targets) {
                Move toTest = new Move(WHITE_KING, a1, target);
                Assert.assertTrue(moves.contains(toTest));
            }
        }

        {
            Position whiteKingH8 = new Position("7K/8/8/8/8/8/8/8 w - - 0 1");

            KingMoves kingMoves = new KingMoves();
            List<Move> moves = new ArrayList<Move>();

            kingMoves.addMoveCandidates(h8, whiteKingH8, moves);
            Assert.assertEquals(3, moves.size());
            for (Move move : moves) {
                Assert.assertEquals(h8, move.getFrom());
            }
            Square[] targets = {g8, g7, h7};
            for (Square target : targets) {
                Move toTest = new Move(WHITE_KING, h8, target);
                Assert.assertTrue(moves.contains(toTest));
            }
        }
    }

    @Test
    public void kingInCentre() {

        {
            Position whiteKingD5 = new Position("8/8/8/3K4/8/8/8/8 w - - 0 1");

            KingMoves kingMoves = new KingMoves();
            List<Move> moves = new ArrayList<Move>();

            kingMoves.addMoveCandidates(d5, whiteKingD5, moves);

            Assert.assertEquals(8, moves.size());
            for (Move move : moves) {
                Assert.assertEquals(d5, move.getFrom());
            }
            Square[] targets = {c6, c6, e6, c5, e5, c4, d4, e4};
            for (Square target : targets) {
                Move toTest = new Move(WHITE_KING, d5, target);
                Assert.assertTrue(toTest.toString(), moves.contains(toTest));
            }
        }
    }

    @Test
    public void kingCaptures() {

        {
            Position whiteKingCapturesTwoPieces = new Position("8/8/4n3/2NKr3/3R4/8/8/8 w - - 0 1");

            KingMoves kingMoves = new KingMoves();
            List<Move> moves = new ArrayList<Move>();

            kingMoves.addMoveCandidates(d5,
                    whiteKingCapturesTwoPieces, moves);

            Assert.assertEquals(6, moves.size());
            for (Move move : moves) {
                Assert.assertEquals(d5, move.getFrom());
            }

            Move capturesBlackKnight = new Move(WHITE_KING, d5, e6, true);
            Move capturesBlackRook = new Move(WHITE_KING, d5, e5, true);

            Assert.assertTrue(capturesBlackKnight.toString(),
                    moves.contains(capturesBlackKnight));
            Assert.assertTrue(capturesBlackRook.toString(),
                    moves.contains(capturesBlackRook));
        }
    }

}
