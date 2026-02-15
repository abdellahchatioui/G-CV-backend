package com.cvgenerator.service;

import com.cvgenerator.model.CvData;
import com.cvgenerator.model.Experience;
import com.cvgenerator.model.Formation;
import com.itextpdf.html2pdf.HtmlConverter;
import com.itextpdf.html2pdf.ConverterProperties;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.time.format.DateTimeFormatter;

@Service
public class CvService {

    private String escapeHtml(String text) {
        if (text == null) return "";
        return text.replace("&", "&amp;")
                   .replace("<", "&lt;")
                   .replace(">", "&gt;")
                   .replace("\"", "&quot;")
                   .replace("'", "&#39;");
    }

    public byte[] generatePdf(CvData cvData) throws Exception {
        try {
            String html = generateHtml(cvData);
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            
            // Configuration pour format A4 professionnel
            ConverterProperties properties = new ConverterProperties();
            properties.setBaseUri(".");
            
            HtmlConverter.convertToPdf(html, outputStream, properties);
            byte[] result = outputStream.toByteArray();
            if (result.length == 0) {
                throw new Exception("Le PDF généré est vide");
            }
            return result;
        } catch (Exception e) {
            throw new Exception("Erreur lors de la conversion HTML vers PDF: " + e.getMessage(), e);
        }
    }

    public String generateHtml(CvData cvData) {
        StringBuilder html = new StringBuilder();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM yyyy", java.util.Locale.FRENCH);

        html.append("<!DOCTYPE html>");
        html.append("<html lang='fr'>");
        html.append("<head>");
        html.append("<meta charset='UTF-8'>");
        html.append("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        html.append("<title>CV - ").append(escapeHtml(cvData.getPrenom() != null ? cvData.getPrenom() : ""))
            .append(" ").append(escapeHtml(cvData.getNom() != null ? cvData.getNom() : "")).append("</title>");
        html.append("<style>");
        html.append("@page { size: A4; margin: 0; }");
        html.append("body { font-family: 'Arial', 'Helvetica', sans-serif; margin: 0; padding: 0; color: #2c3e50; font-size: 10pt; line-height: 1.5; }");
        html.append(".cv-container { display: flex; min-height: 29.7cm; }");
        html.append(".left-column { width: 35%; background-color: #e3f2fd; padding: 20px; }");
        html.append(".right-column { width: 65%; background-color: white; padding: 25px; }");
        html.append(".photo-section { text-align: center; margin-bottom: 20px; }");
        html.append(".photo { width: 150px; height: 150px; border-radius: 50%; object-fit: cover; border: 3px solid white; margin: 0 auto; display: block; }");
        html.append(".name { font-size: 24pt; font-weight: bold; color: #000; margin: 15px 0 5px 0; text-align: center; }");
        html.append(".title { font-size: 12pt; color: #000; margin-bottom: 20px; text-align: center; }");
        html.append(".section-header { background-color: #000; color: white; padding: 8px 12px; margin: 20px 0 10px 0; font-size: 11pt; font-weight: bold; }");
        html.append(".section-content { margin-bottom: 15px; }");
        html.append(".info-item { margin: 8px 0; font-size: 9pt; display: flex; align-items: start; }");
        html.append(".info-icon { width: 16px; height: 16px; margin-right: 8px; flex-shrink: 0; margin-top: 2px; }");
        html.append(".info-text { flex: 1; }");
        html.append(".skill-list, .langue-list, .loisir-list { list-style: none; padding: 0; margin: 5px 0; }");
        html.append(".skill-list li, .langue-list li, .loisir-list li { margin: 5px 0; padding-left: 15px; position: relative; font-size: 9pt; }");
        html.append(".skill-list li:before, .langue-list li:before, .loisir-list li:before { content: '•'; position: absolute; left: 0; color: #000; font-weight: bold; }");
        html.append(".right-section { margin-bottom: 25px; }");
        html.append(".right-section-header { font-size: 14pt; font-weight: bold; margin-bottom: 15px; display: flex; align-items: center; }");
        html.append(".right-section-icon { width: 20px; height: 20px; margin-right: 10px; }");
        html.append(".about-text { font-size: 10pt; line-height: 1.6; text-align: justify; }");
        html.append(".experience-item, .formation-item { margin-bottom: 20px; }");
        html.append(".exp-date, .form-date { font-size: 9pt; color: #666; margin-bottom: 5px; }");
        html.append(".exp-title, .form-title { font-size: 12pt; font-weight: bold; color: #000; margin: 5px 0; }");
        html.append(".exp-company, .form-institution { font-size: 10pt; color: #555; margin-bottom: 8px; }");
        html.append(".exp-description { font-size: 9pt; margin-top: 8px; }");
        html.append(".exp-description ul { margin: 5px 0; padding-left: 20px; }");
        html.append(".exp-description li { margin: 3px 0; }");
        html.append("</style>");
        html.append("</head>");
        html.append("<body>");
        html.append("<div class='cv-container'>");
        
        // COLONNE GAUCHE (BLEUE)
        html.append("<div class='left-column'>");
        
        // Photo et Nom
        html.append("<div class='photo-section'>");
        if (cvData.getPhotoBase64() != null && !cvData.getPhotoBase64().isEmpty()) {
            html.append("<img src='data:image/jpeg;base64,").append(cvData.getPhotoBase64())
                .append("' class='photo' alt='Photo de profil' />");
        } else {
            html.append("<div class='photo' style='background: #ccc; display: flex; align-items: center; justify-content: center; font-size: 60pt; color: white;'>👤</div>");
        }
        html.append("<div class='name'>").append(escapeHtml(cvData.getPrenom() != null ? cvData.getPrenom() : ""))
            .append(" ").append(escapeHtml(cvData.getNom() != null ? cvData.getNom() : "")).append("</div>");
        if (cvData.getTitreProfessionnel() != null && !cvData.getTitreProfessionnel().isEmpty()) {
            html.append("<div class='title'>").append(escapeHtml(cvData.getTitreProfessionnel())).append("</div>");
        }
        html.append("</div>");
        
        // PROFIL
        html.append("<div class='section-header'>PROFIL</div>");
        html.append("<div class='section-content'>");
        
        if (cvData.getAdresse() != null || cvData.getVille() != null) {
            html.append("<div class='info-item'>");
            html.append("<span class='info-icon'>📍</span>");
            html.append("<span class='info-text'><strong>ADRESSE</strong><br>");
            if (cvData.getAdresse() != null) html.append(escapeHtml(cvData.getAdresse()));
            if (cvData.getVille() != null) {
                if (cvData.getAdresse() != null) html.append(", ");
                html.append(escapeHtml(cvData.getVille()));
            }
            if (cvData.getCodePostal() != null) html.append(" ").append(escapeHtml(cvData.getCodePostal()));
            html.append("</span></div>");
        }
        
        if (cvData.getTelephone() != null && !cvData.getTelephone().isEmpty()) {
            html.append("<div class='info-item'>");
            html.append("<span class='info-icon'>📞</span>");
            html.append("<span class='info-text'><strong>TÉLÉPHONE</strong><br>").append(escapeHtml(cvData.getTelephone())).append("</span></div>");
        }
        
        if (cvData.getEmail() != null && !cvData.getEmail().isEmpty()) {
            html.append("<div class='info-item'>");
            html.append("<span class='info-icon'>✉</span>");
            html.append("<span class='info-text'><strong>EMAIL</strong><br>").append(escapeHtml(cvData.getEmail())).append("</span></div>");
        }
        
        if (cvData.getPermis() != null && !cvData.getPermis().isEmpty()) {
            html.append("<div class='info-item'>");
            html.append("<span class='info-icon'>🚗</span>");
            html.append("<span class='info-text'><strong>PERMIS</strong><br>").append(escapeHtml(cvData.getPermis())).append("</span></div>");
        }
        
        html.append("</div>");
        
        // COMPÉTENCES
        if (cvData.getCompetences() != null && !cvData.getCompetences().isEmpty()) {
            html.append("<div class='section-header'>COMPÉTENCES</div>");
            html.append("<ul class='skill-list'>");
            for (String comp : cvData.getCompetences()) {
                if (comp != null && !comp.isEmpty()) {
                    html.append("<li>").append(escapeHtml(comp)).append("</li>");
                }
            }
            html.append("</ul>");
        }
        
        // LANGUES
        if (cvData.getLangues() != null && !cvData.getLangues().isEmpty()) {
            html.append("<div class='section-header'>LANGUES</div>");
            html.append("<ul class='langue-list'>");
            for (String langue : cvData.getLangues()) {
                if (langue != null && !langue.isEmpty()) {
                    html.append("<li>").append(escapeHtml(langue)).append("</li>");
                }
            }
            html.append("</ul>");
        }
        
        // LOISIRS
        if (cvData.getLoisirs() != null && !cvData.getLoisirs().isEmpty()) {
            html.append("<div class='section-header'>LOISIRS</div>");
            html.append("<ul class='loisir-list'>");
            for (String loisir : cvData.getLoisirs()) {
                if (loisir != null && !loisir.isEmpty()) {
                    html.append("<li>").append(escapeHtml(loisir)).append("</li>");
                }
            }
            html.append("</ul>");
        }
        
        html.append("</div>"); // Fin colonne gauche
        
        // COLONNE DROITE (BLANCHE)
        html.append("<div class='right-column'>");
        
        // À PROPOS DE MOI
        if (cvData.getResume() != null && !cvData.getResume().isEmpty()) {
            html.append("<div class='right-section'>");
            html.append("<div class='right-section-header'>");
            html.append("<span class='right-section-icon'>👥</span>");
            html.append("<span>À PROPOS DE MOI</span>");
            html.append("</div>");
            html.append("<div class='about-text'>").append(escapeHtml(cvData.getResume())).append("</div>");
            html.append("</div>");
        }
        
        // EXPÉRIENCES PROFESSIONNELLES
        if (cvData.getExperiences() != null && !cvData.getExperiences().isEmpty()) {
            html.append("<div class='right-section'>");
            html.append("<div class='right-section-header'>");
            html.append("<span class='right-section-icon'>💼</span>");
            html.append("<span>EXPÉRIENCES PROFESSIONNELLES</span>");
            html.append("</div>");
            
            for (Experience exp : cvData.getExperiences()) {
                if (exp == null) continue;
                html.append("<div class='experience-item'>");
                
                // Dates
                String dateStr = "";
                if (exp.getDateDebut() != null) {
                    dateStr = exp.getDateDebut().format(formatter);
                }
                dateStr += " - ";
                if (exp.isEnCours()) {
                    dateStr += "Aujourd'hui";
                } else if (exp.getDateFin() != null) {
                    dateStr += exp.getDateFin().format(formatter);
                }
                html.append("<div class='exp-date'>").append(dateStr).append("</div>");
                
                // Titre
                if (exp.getPoste() != null && !exp.getPoste().isEmpty()) {
                    html.append("<div class='exp-title'>").append(escapeHtml(exp.getPoste())).append("</div>");
                }
                
                // Entreprise et lieu
                if (exp.getEntreprise() != null || exp.getLieu() != null) {
                    html.append("<div class='exp-company'>");
                    if (exp.getEntreprise() != null) html.append(escapeHtml(exp.getEntreprise()));
                    if (exp.getLieu() != null && !exp.getLieu().isEmpty()) {
                        if (exp.getEntreprise() != null) html.append(", ");
                        html.append(escapeHtml(exp.getLieu()));
                    }
                    html.append("</div>");
                }
                
                // Description
                if (exp.getDescription() != null && !exp.getDescription().isEmpty()) {
                    html.append("<div class='exp-description'>");
                    // Convertir les retours à la ligne en listes si nécessaire
                    String desc = exp.getDescription();
                    if (desc.contains("\n") || desc.contains("•") || desc.contains("-")) {
                        html.append("<ul>");
                        String[] lines = desc.split("[\n•-]");
                        for (String line : lines) {
                            line = line.trim();
                            if (!line.isEmpty()) {
                                html.append("<li>").append(escapeHtml(line)).append("</li>");
                            }
                        }
                        html.append("</ul>");
                    } else {
                        html.append(escapeHtml(desc));
                    }
                    html.append("</div>");
                }
                
                html.append("</div>");
            }
            html.append("</div>");
        }
        
        // FORMATIONS
        if (cvData.getFormations() != null && !cvData.getFormations().isEmpty()) {
            html.append("<div class='right-section'>");
            html.append("<div class='right-section-header'>");
            html.append("<span class='right-section-icon'>📚</span>");
            html.append("<span>FORMATIONS</span>");
            html.append("</div>");
            
            for (Formation form : cvData.getFormations()) {
                if (form == null) continue;
                html.append("<div class='formation-item'>");
                
                // Date
                if (form.getDateObtention() != null) {
                    html.append("<div class='form-date'>").append(form.getDateObtention().format(formatter)).append("</div>");
                }
                
                // Diplôme
                if (form.getDiplome() != null && !form.getDiplome().isEmpty()) {
                    html.append("<div class='form-title'>").append(escapeHtml(form.getDiplome())).append("</div>");
                }
                
                // Établissement
                if (form.getEtablissement() != null || form.getLieu() != null) {
                    html.append("<div class='form-institution'>");
                    if (form.getEtablissement() != null) html.append(escapeHtml(form.getEtablissement()));
                    if (form.getLieu() != null && !form.getLieu().isEmpty()) {
                        if (form.getEtablissement() != null) html.append(", ");
                        html.append(escapeHtml(form.getLieu()));
                    }
                    html.append("</div>");
                }
                
                html.append("</div>");
            }
            html.append("</div>");
        }
        
        html.append("</div>"); // Fin colonne droite
        html.append("</div>"); // Fin cv-container
        html.append("</body>");
        html.append("</html>");

        return html.toString();
    }
}
