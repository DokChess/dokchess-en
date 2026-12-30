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

package org.dokchess.opening.polyglot;

import org.dokchess.domain.Move;
import org.dokchess.domain.Position;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class SelectionModeTest {

    PolyglotOpeningBook book = null;

    @Before
    public void loadBook() throws IOException {
        InputStream is = getClass().getClassLoader().getResourceAsStream(
                "org/dokchess/opening/polyglot/demoBook.bin");
        book = new PolyglotOpeningBook(is);
    }


    @Test
    public void mostPlayed() {
        book.setSelectionMode(SelectionMode.MOST_PLAYED);

        Position position = new Position();
        List<BookEntry> entries = book.findEntriesByFen(position.toString());

        // Zug mit hoechstem Gewicht in der Liste ermitteln
        int maxWeight = Integer.MIN_VALUE;
        BookEntry move1 = null;
        for (BookEntry e : entries) {
            if (e.getWeightAsInt() > maxWeight) {
                move1 = e;
                maxWeight = e.getWeightAsInt();
            }
        }

        // Pruefen, dass der geliefert wird.
        Move move2 = book.lookUpMove(position);
        Assert.assertEquals(move1.getMoveFrom(), move2.getFrom().toString());
        Assert.assertEquals(move1.getMoveTo(), move2.getTo().toString());
    }

    @Test
    public void first() {
        book.setSelectionMode(SelectionMode.FIRST);

        Position position = new Position();
        List<BookEntry> entries = book.findEntriesByFen(position.toString());
        BookEntry move1 = entries.get(0);

        Move move2 = book.lookUpMove(position);
        Assert.assertEquals(move1.getMoveFrom(), move2.getFrom().toString());
        Assert.assertEquals(move1.getMoveTo(), move2.getTo().toString());
    }

    @Test
    public void random() {
        book.setSelectionMode(SelectionMode.RANDOM);

        Position start = new Position();
        Move move = book.lookUpMove(start);

        Assert.assertNotNull(move);
    }
}
