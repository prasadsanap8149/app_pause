import 'package:flutter/material.dart';

class PermissionExplanationScreen extends StatelessWidget {
  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: Text('Permissions')),
      body: Padding(
        padding: EdgeInsets.all(16.0),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            Text('Why permissions are needed', style: TextStyle(fontSize: 18, fontWeight: FontWeight.bold)),
            SizedBox(height: 8),
            Text('- Accessibility: detect which app is in the foreground.'),
            Text('- Usage access: supplementary detection and stability.'),
            Text('- Overlay (Draw over apps): show a full-screen blocking UI.'),
            SizedBox(height: 12),
            Text('Follow the buttons on the main screen to open the right settings.'),
          ],
        ),
      ),
    );
  }
}
