package org.example.springmusicupload.controller;

import jakarta.servlet.ServletContext;
import org.example.springmusicupload.model.Song;
import org.example.springmusicupload.service.ISongService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

@Controller
public class SongController {

    @Autowired
    private ISongService songService;

    @Autowired
    private ServletContext context;

    private final String[] ACCEPTED_EXT = {".mp3", ".wav", ".ogg", ".m4p"};

    @GetMapping("/upload")
    public String uploadForm(Model model) {
        model.addAttribute("song", new Song());
        return "upload";
    }

    @PostMapping("/upload")
    public String handleUpload(
            @ModelAttribute("song") Song song,
            @RequestParam("file") MultipartFile file,
            Model model
    ) throws Exception {

        if (file.isEmpty()) {
            model.addAttribute("error", "Vui lòng chọn file!");
            return "upload";
        }

        // Validate extension
        String filename = file.getOriginalFilename();
        boolean valid = false;

        for (String ext : ACCEPTED_EXT) {
            if (filename.toLowerCase().endsWith(ext)) {
                valid = true;
                break;
            }
        }

        if (!valid) {
            model.addAttribute("error",
                    "File không hợp lệ! Chỉ chấp nhận .mp3, .wav, .ogg, .m4p");
            return "upload";
        }

        // Lưu file vào thư mục uploads/
        String uploadDir = context.getRealPath("/uploads/");
        new File(uploadDir).mkdirs();

        String filePath = uploadDir + filename;
        file.transferTo(new File(filePath));

        song.setFilePath("uploads/" + filename);

        // Lưu vào service
        songService.saveSong(song);

        return "redirect:/songs";
    }

    @GetMapping("/songs")
    public String listSongs(Model model) {
        model.addAttribute("songs", songService.getAllSongs());
        return "list";
    }
}