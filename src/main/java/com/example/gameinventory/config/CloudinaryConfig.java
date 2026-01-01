package com.example.gameinventory.config;

import com.cloudinary.Cloudinary;
import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CloudinaryConfig {

    private final Dotenv dotenv;


    public CloudinaryConfig(Dotenv dotenv) {
        this.dotenv = dotenv;
    }

    @Bean
    public Cloudinary cloudinary() {
        String cloudinaryUrl = dotenv.get("CLOUDINARY_URL");
        if (cloudinaryUrl == null || cloudinaryUrl.isEmpty()) {
            throw new IllegalStateException("CLOUDINARY_URL is not set in the .env file");
        }
        return new Cloudinary(cloudinaryUrl);
    }
}
