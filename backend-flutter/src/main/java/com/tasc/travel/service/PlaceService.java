package com.tasc.travel.service;

import com.tasc.travel.model.Place;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlaceService {

    public List<Place> getAllPlace() {
        return List.of(
            Place.builder().id(1).name("Hoi An").imageUrl("https://images.unsplash.com/photo-1559592413-7cec4d0cae2b?w=400").rating(4.0).isFavorite(false).category("all").build(),
            Place.builder().id(2).name("Sai Gon").imageUrl("https://images.unsplash.com/photo-1583417319070-4a69db38a482?w=400").rating(4.5).isFavorite(true).category("hotels").build(),
            Place.builder().id(3).name("Ha Noi").imageUrl("https://images.unsplash.com/photo-1509030450996-dd1a26dda07a?w=400").rating(4.2).isFavorite(false).category("flights").build(),
            Place.builder().id(4).name("Da Nang").imageUrl("https://images.unsplash.com/photo-1559592413-7cec4d0cae2b?w=400").rating(4.8).isFavorite(true).category("all").build(),
            Place.builder().id(5).name("Nha Trang").imageUrl("https://images.unsplash.com/photo-1537996194471-e657df975ab4?w=400").rating(4.3).isFavorite(false).category("hotels").build(),
            Place.builder().id(6).name("Phu Quoc").imageUrl("https://images.unsplash.com/photo-1540202404-d0c7fe46a087?w=400").rating(4.7).isFavorite(true).category("flights").build(),
            Place.builder().id(7).name("Hue").imageUrl("https://images.unsplash.com/photo-1573270689103-d7a4e42b609a?w=400").rating(4.1).isFavorite(false).category("all").build(),
            Place.builder().id(8).name("Da Lat").imageUrl("https://images.unsplash.com/photo-1555899434-94d1368aa7af?w=400").rating(4.6).isFavorite(true).category("hotels").build()
        );
    }
}
