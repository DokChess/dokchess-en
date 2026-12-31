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

import org.dokchess.domain.Colour;
import org.dokchess.domain.Move;
import org.dokchess.domain.Piece;
import org.dokchess.domain.Position;
import org.junit.Assert;
import org.junit.Test;

import java.util.Collection;

import static org.dokchess.domain.PieceType.PAWN;
import static org.dokchess.domain.Squares.*;

/**
 * Legality of en passant captures: the captured pawn must be gone when check is tested.
 */
public class EnPassantTest {

    private static final Piece WHITE_PAWN = new Piece(PAWN, Colour.WHITE);

    private final ChessRules rules = new DefaultChessRules();

    @Test
    public void capturingTheCheckingPawnEnPassantIsLegal() {

        // The black pawn has just advanced d7-d5 and gives check
        Position position = new Position("4k3/8/8/3pP3/4K3/8/8/8 w - d6 0 1");

        Collection<Move> moves = rules.getLegalMoves(position);

        Assert.assertTrue(moves.contains(new Move(WHITE_PAWN, e5, d6, true)));
    }

    @Test
    public void enPassantExposingOwnKingIsIllegal() {

        // Capturing removes both pawns from rank 5, opening the line from the rook to the king
        Position position = new Position("4k3/8/8/K2pP2r/8/8/8/8 w - d6 0 1");

        Collection<Move> moves = rules.getLegalMoves(position);

        Assert.assertFalse(moves.contains(new Move(WHITE_PAWN, e5, d6, true)));
    }
}
