package com.tubes.picturesharing.account;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccountStatistic {
    private int totalPosts;
    private int totalViews;
    private int likesReceived;
    private int commentsReceived;
    private int likesGiven;
    private String topTag;
}
