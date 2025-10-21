package dev.ddanylenko.dev_shop.good.model;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

@ToString
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Images {
    private List<String> images = new ArrayList<>();
}
