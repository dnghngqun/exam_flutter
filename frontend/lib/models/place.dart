class Place {
  final int id;
  final String name;
  final String imageUrl;
  final double rating;
  final bool isFavorite;
  final String category;

  Place({
    required this.id,
    required this.name,
    required this.imageUrl,
    required this.rating,
    this.isFavorite = false,
    this.category = 'all',
  });

  factory Place.fromJson(Map<String, dynamic> json) {
    return Place(
      id: json['id'] as int,
      name: json['name'] as String,
      imageUrl: json['imageUrl'] as String,
      rating: (json['rating'] as num).toDouble(),
      isFavorite: json['isFavorite'] as bool? ?? false,
      category: json['category'] as String? ?? 'all',
    );
  }

  Place copyWith({bool? isFavorite}) {
    return Place(
      id: id,
      name: name,
      imageUrl: imageUrl,
      rating: rating,
      isFavorite: isFavorite ?? this.isFavorite,
      category: category,
    );
  }
}
