import 'package:flutter/material.dart';
import 'package:flutter_test/flutter_test.dart';
import 'package:integration_test/integration_test.dart';
import 'package:latihan/note_form_page.dart';
import 'package:firebase_core/firebase_core.dart';

void main() async {
  IntegrationTestWidgetsFlutterBinding.ensureInitialized();

  await Firebase.initializeApp();

  testWidgets('NoteFormPage shows validation errors when fields are empty', (
    tester,
  ) async {
    await tester.pumpWidget(const MaterialApp(home: NoteFormPage()));

    await tester.tap(find.text('Simpan'));
    await tester.pumpAndSettle();

    expect(find.text('Judul wajib'), findsOneWidget);
    expect(find.text('Isi wajib'), findsOneWidget);
  });
}
