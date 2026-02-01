import 'package:flutter/material.dart';
import 'screens/app_picker_screen.dart';
import 'services/platform_service.dart';

void main() async {
  WidgetsFlutterBinding.ensureInitialized();
  await PlatformService.init();
  runApp(MyApp());
}

class MyApp extends StatelessWidget {
  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'App Pause',
      theme: ThemeData(primarySwatch: Colors.blue),
      home: AppPickerScreen(),
    );
  }
}
