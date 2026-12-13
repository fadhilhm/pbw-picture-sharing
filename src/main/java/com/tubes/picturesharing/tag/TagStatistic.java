package com.tubes.picturesharing.tag;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TagStatistic {
    private String topTagName;
    private Integer topTagCount;
}
