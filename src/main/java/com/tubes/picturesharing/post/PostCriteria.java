package com.tubes.picturesharing.post;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PostCriteria {
    private List<String> usernames;
    private List<String> tags;
    private List<String> keywords;

    public static PostCriteria parse(String query) {
        List<String> usernames = new ArrayList<>();
        List<String> tags = new ArrayList<>();
        List<String> keywords = new ArrayList<>();

        if (query != null && !query.isBlank()) {
            for (String token : query.trim().split("\\s+")) {
                if (token.startsWith("@") && token.length() > 1) {
                    usernames.add(token.substring(1));
                } else if (token.startsWith("#") && token.length() > 1) {
                    tags.add(token.substring(1));
                } else {
                    keywords.add(token);
                }
            }
        }

        return new PostCriteria(usernames, tags, keywords);
    }
}

