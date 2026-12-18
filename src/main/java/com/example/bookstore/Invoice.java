package com.example.bookstore;

import java.io.ByteArrayOutputStream;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

/** Makes the PDF invoice for an order. */
public final class Invoice {

    private Invoice() {
    }

    public static byte[] forBook(String line) throws DocumentException {
        var bytes = new ByteArrayOutputStream();
        var document = new Document();
        PdfWriter.getInstance(document, bytes);
        document.open();
        document.add(new Paragraph("Invoice"));
        document.add(new Paragraph(line));
        document.close();
        return bytes.toByteArray();
    }
}
