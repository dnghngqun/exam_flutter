import 'dart:convert';
import 'package:http/http.dart' as http;
import '../models/place.dart';

class PlaceApiService {
  static const String _baseUrl = 'http://localhost:8080/api';

  static final PlaceApiService _instance = PlaceApiService._internal();
  factory PlaceApiService() => _instance;
  PlaceApiService._internal();

  Future<List<Place>> getAllPlace() async {
    try {
      final response = await http.get(Uri.parse('$_baseUrl/getAllPlace'));

      if (response.statusCode == 200) {
        final List<dynamic> jsonData = json.decode(response.body);
        return jsonData.map((json) => Place.fromJson(json)).toList();
      } else {
        throw Exception('Failed to load places');
      }
    } catch (e) {
      throw Exception('Failed to connect to server: $e');
    }
  }
}
