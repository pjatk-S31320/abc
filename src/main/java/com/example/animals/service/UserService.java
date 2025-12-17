package com.example.animals.service;

import com.example.animals.dto.AnimalPostDto;
import com.example.animals.model.User;
import org.openpdf.text.*;
import org.openpdf.text.pdf.PdfWriter;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;
import java.util.Set;

@Service
public class UserService {
    User user = new User("Ami", "Gami");

    public void unComplete(AnimalPostDto apdb) {
        user.getScoring().setStreak(0);
        user.getScoring().getBadGuesses().add(apdb.binomialName);
    }

    public void Complete(AnimalPostDto apdt) {
        if (!user.getScoring().getGoodGuesses().contains(apdt.binomialName)) {
            user.getScoring().setStreak(user.getScoring().getStreak() + 1);
        }
        user.getScoring().getGoodGuesses().add(apdt.binomialName);

    }

    public int getPoints() {
        return user.getScoring().getGoodGuesses().size();

    }

    public int getStreak() {
        return user.getScoring().getStreak();
    }

    public Map<String, Set<String>> getLists() {
        return Map.of(
                "dobre odp", user.getScoring().getGoodGuesses(),
                "zle odp", user.getScoring().getBadGuesses()
        );
    }


    public ResponseEntity<Resource> generateCertificate() throws IOException {

        String firstName = user.getFirstName();
        String lastName = user.getLastName();

        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            Document document = new Document(PageSize.A4);
            PdfWriter.getInstance(document, out);
            document.open();

            Font titleFont = new Font(Font.HELVETICA, 28, Font.BOLD);
            Font textFont = new Font(Font.HELVETICA, 16);

            Paragraph title = new Paragraph("CERTYFIKAT", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            title.setSpacingAfter(40);

            Paragraph text = new Paragraph(
                    "Certyfikat ukończenia gra dla " + firstName + " " + lastName,
                    textFont
            );
            text.setAlignment(Element.ALIGN_CENTER);

            document.add(title);
            document.add(text);
            document.close();

        } catch (Exception e) {
            throw new RuntimeException("Błąd generowania PDF", e);
        }

        Resource resource = new ByteArrayResource(out.toByteArray());

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"certyfikat.pdf\"")
                .contentType(MediaType.APPLICATION_PDF)
                .contentLength(resource.contentLength())
                .body(resource);
    }
}

