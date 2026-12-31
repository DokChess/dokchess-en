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

import static org.dokchess.domain.Squares.e1;
import static org.dokchess.domain.Squares.e8;

public class CastlingMovesTest {

    private static final Piece WHITE_KING = new Piece(PieceType.KING, Colour.WHITE);
    private static final Piece BLACK_KING = new Piece(PieceType.KING, Colour.BLACK);

    @Test
    public void whiteCastlingsAllowed() {
        Position position = new Position("r3k2r/ppp2ppp/8/3p4/3P4/8/PPP2PPP/R3K2R w KQkq - 0 1");

        CastlingMoves castlingMoves = new CastlingMoves();
        List<Move> moves = new ArrayList<Move>();

        castlingMoves.addMoveCandidates(e1, position, moves);
        Assert.assertEquals(2, moves.size());
        for (Move move : moves) {
            Assert.assertTrue(move.getPiece().equals(WHITE_KING));
            Assert.assertEquals(e1, move.getFrom());
        }
    }

    @Test
    public void whiteCastlingsNotAllowed() {
        Position position = new Position("r3k2r/ppp2ppp/8/3p4/3P4/8/PPP2PPP/R3K2R w kq - 0 1");

        CastlingMoves castlingMoves = new CastlingMoves();
        List<Move> moves = new ArrayList<Move>();

        castlingMoves.addMoveCandidates(e1, position, moves);
        Assert.assertEquals(0, moves.size());
    }

    @Test
    public void blackCastlingsAllowed() {
        Position position = new Position("r3k2r/ppp2ppp/8/3p4/3P4/8/PPP2PPP/R3K2R b KQkq - 0 1");

        CastlingMoves castlingMoves = new CastlingMoves();
        List<Move> moves = new ArrayList<Move>();

        castlingMoves.addMoveCandidates(e8, position, moves);
        Assert.assertEquals(2, moves.size());
        for (Move move : moves) {
            Assert.assertTrue(move.getPiece().equals(BLACK_KING));
            Assert.assertEquals(e8, move.getFrom());
        }
    }

    @Test
    public void blackCastlingsNotAllowed() {
        Position position = new Position("r3k2r/ppp2ppp/8/3p4/3P4/8/PPP2PPP/R3K2R b KQ - 0 1");

        CastlingMoves castlingMoves = new CastlingMoves();
        List<Move> moves = new ArrayList<Move>();

        castlingMoves.addMoveCandidates(e8, position, moves);
        Assert.assertEquals(0, moves.size());
    }

    @Test
    public void squaresMustBeFreeForWhite() {
        Position position = new Position("rn2kb1r/ppp2ppp/8/3p4/3P4/8/PPP2PPP/RN2KB1R w KQkq - 0 1");
        CastlingMoves castlingMoves = new CastlingMoves();
        List<Move> moves = new ArrayList<Move>();

        castlingMoves.addMoveCandidates(e1, position, moves);
        Assert.assertEquals(0, moves.size());
    }

    @Test
    public void squaresMustBeFreeForBlack() {
        Position position = new Position("rn2kb1r/ppp2ppp/8/3p4/3P4/8/PPP2PPP/RN2KB1R b KQkq - 0 1");
        CastlingMoves castlingMoves = new CastlingMoves();
        List<Move> moves = new ArrayList<Move>();

        castlingMoves.addMoveCandidates(e8, position, moves);
        Assert.assertEquals(0, moves.size());
    }

    @Test
    public void kingMustNotBeInCheckForWhite() {
        Position position = new Position("r3k2r/ppp2ppp/8/1B1pq3/3P4/8/PPP2PPP/R3K2R w KQkq - 0 1");
        CastlingMoves castlingMoves = new CastlingMoves();
        List<Move> moves = new ArrayList<Move>();

        castlingMoves.addMoveCandidates(e1, position, moves);
        Assert.assertEquals(0, moves.size());
    }

    @Test
    public void kingMustNotBeInCheckForBlack() {
        Position position = new Position("r3k2r/ppp2ppp/8/1B1pq3/3P4/8/PPP2PPP/R3K2R b KQkq - 0 1");
        CastlingMoves castlingMoves = new CastlingMoves();
        List<Move> moves = new ArrayList<Move>();

        castlingMoves.addMoveCandidates(e8, position, moves);
        Assert.assertEquals(0, moves.size());
    }

    @Test
    public void kingMustNotCastleThroughAttackedSquaresForWhite() {
        Position position = new Position("r3k2r/ppp2ppp/8/1b6/1B1Q1b2/8/PPP2PPP/R3K2R w KQkq - 0 1");
        CastlingMoves castlingMoves = new CastlingMoves();
        List<Move> moves = new ArrayList<Move>();

        castlingMoves.addMoveCandidates(e1, position, moves);
        Assert.assertEquals(0, moves.size());
    }

    @Test
    public void kingMustNotCastleThroughAttackedSquaresForBlack() {
        Position position = new Position("r3k2r/ppp2ppp/8/1b6/1B1Q1b2/8/PPP2PPP/R3K2R b KQkq - 0 1");
        CastlingMoves castlingMoves = new CastlingMoves();
        List<Move> moves = new ArrayList<Move>();

        castlingMoves.addMoveCandidates(e8, position, moves);
        Assert.assertEquals(0, moves.size());
    }

    @Test
    public void noCastlingWithoutRooksForWhite() {
        Position position = new Position("r3k2r/8/8/8/8/8/8/4K3 w KQ - 0 1");
        CastlingMoves castlingMoves = new CastlingMoves();
        List<Move> moves = new ArrayList<Move>();

        castlingMoves.addMoveCandidates(e1, position, moves);
        Assert.assertEquals(0, moves.size());
    }

    @Test
    public void noCastlingWithoutRooksForBlack() {
        Position position = new Position("4k3/8/8/8/8/8/8/R3K2R b kq - 0 1");
        CastlingMoves castlingMoves = new CastlingMoves();
        List<Move> moves = new ArrayList<Move>();

        castlingMoves.addMoveCandidates(e8, position, moves);
        Assert.assertEquals(0, moves.size());
    }

    @Test
    public void noCastlingWithBishopInTheCornerForWhite() {
        Position position = new Position("4k3/8/8/8/8/8/8/4K2b w K - 0 1");
        CastlingMoves castlingMoves = new CastlingMoves();
        List<Move> moves = new ArrayList<Move>();

        castlingMoves.addMoveCandidates(e1, position, moves);
        Assert.assertEquals(0, moves.size());
    }

    @Test
    public void noCastlingWithBishopInTheCornerForBlack() {
        Position position = new Position("4k2B/8/8/8/8/8/8/4K3 b k - 0 1");
        CastlingMoves castlingMoves = new CastlingMoves();
        List<Move> moves = new ArrayList<Move>();

        castlingMoves.addMoveCandidates(e8, position, moves);
        Assert.assertEquals(0, moves.size());
    }
}
