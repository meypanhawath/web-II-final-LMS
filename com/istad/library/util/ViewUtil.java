package com.istad.library.util;

import com.istad.library.model.Book;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.CellStyle;
import org.nocrala.tools.texttablefmt.Table;
import java.util.List;

public class ViewUtil {

    public static void printMenu() {
        // 1. Create Styles
        CellStyle centerStyle = new CellStyle(CellStyle.HorizontalAlign.center);
        CellStyle leftStyle = new CellStyle(CellStyle.HorizontalAlign.left);

        // 2. Create a Table with a specific width
        Table table = new Table(1, BorderStyle.UNICODE_ROUND_BOX_WIDE);
        table.setColumnWidth(0, 65, 65);

        // 3. Add Title (Centred)
        table.addCell("LIBRARY MANAGEMENT SYSTEM", centerStyle);

        // 4. Add an Empty Line for spacing
        table.addCell(" ", centerStyle);

        // 5. Add Menu Options
        String padding = "                         ";

        table.addCell(padding + "1. List All Books", leftStyle);
        table.addCell(padding + "2. Add New Book", leftStyle);
        table.addCell(padding + "3. Delete Book", leftStyle);
        table.addCell(padding + "0. Exit", leftStyle);

        // 6. Add Bottom spacing
        table.addCell(" ", centerStyle);

        // Render
        System.out.println(table.render());
    }

    public static void printHeader(String text) {
        Table table = new Table(1, BorderStyle.UNICODE_ROUND_BOX_WIDE);
        CellStyle centerStyle = new CellStyle(CellStyle.HorizontalAlign.center);
        table.setColumnWidth(0, 65, 65);

        table.addCell(text, centerStyle);
        System.out.println(table.render());
    }

    public static void printBookList(List<Book> books) {
        Table table = new Table(4, BorderStyle.UNICODE_ROUND_BOX_WIDE);

        // Headers
        table.addCell("ID");
        table.addCell("TITLE");
        table.addCell("AUTHOR");
        table.addCell("YEAR");

        if (books.isEmpty()) {
            table.addCell("No Books");
            table.addCell("-");
            table.addCell("-");
            table.addCell("-");
        } else {
            for (Book b : books) {
                table.addCell(b.getId() == null ? "N/A" : b.getId());
                table.addCell(b.getTitle());
                table.addCell(b.getAuthor());
                table.addCell(String.valueOf(b.getPublishedYear()));
            }
        }
        System.out.println(table.render());
    }
}