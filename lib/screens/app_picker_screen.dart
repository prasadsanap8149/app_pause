import 'package:flutter/material.dart';
import 'dart:async';
import 'package:device_apps/device_apps.dart';
import '../services/platform_service.dart';

class AppPickerScreen extends StatefulWidget {
  @override
  _AppPickerScreenState createState() => _AppPickerScreenState();
}

class _AppPickerScreenState extends State<AppPickerScreen> {
  List<Application> _apps = [];
  Application? _selectedApp;
  DateTime? _selectedDateTime;

  @override
  void initState() {
    super.initState();
    _loadApps();
  }

  Future<void> _loadApps() async {
    // device_apps package is optional; if not available replace with placeholder
    List<Application> apps = await DeviceApps.getInstalledApplications(
      includeAppIcons: true,
      includeSystemApps: false,
      onlyAppsWithLaunchIntent: true,
    );
    setState(() => _apps = apps);
  }

  Future<void> _pickDateTime() async {
    final date = await showDatePicker(
      context: context,
      initialDate: DateTime.now().add(Duration(minutes: 1)),
      firstDate: DateTime.now(),
      lastDate: DateTime.now().add(Duration(days: 365)),
    );
    if (date == null) return;
    final time = await showTimePicker(
      context: context,
      initialTime: TimeOfDay.now(),
    );
    if (time == null) return;
    setState(() => _selectedDateTime = DateTime(date.year, date.month, date.day, time.hour, time.minute));
  }

  Future<void> _lockSelectedApp() async {
    if (_selectedApp == null || _selectedDateTime == null) return;
    final unlockTs = _selectedDateTime!.millisecondsSinceEpoch;
    await PlatformService.lockApp(_selectedApp!.packageName, unlockTs);
    ScaffoldMessenger.of(context).showSnackBar(SnackBar(content: Text('App locked until ${_selectedDateTime!}')));
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: Text('App Pause')),
      body: Column(
        children: [
          Padding(
            padding: EdgeInsets.all(8.0),
            child: ElevatedButton(
              onPressed: () async {
                await PlatformService.openOverlayPermission();
              },
              child: Text('Grant Overlay Permission'),
            ),
          ),
          Padding(
            padding: EdgeInsets.all(8.0),
            child: ElevatedButton(
              onPressed: () async {
                await PlatformService.openUsagePermission();
              },
              child: Text('Grant Usage Access'),
            ),
          ),
          Padding(
            padding: EdgeInsets.all(8.0),
            child: ElevatedButton(
              onPressed: () async {
                await PlatformService.openAccessibilitySettings();
              },
              child: Text('Enable Accessibility Service'),
            ),
          ),
          ListTile(
            title: Text(_selectedApp?.appName ?? 'No app selected'),
            subtitle: Text(_selectedApp?.packageName ?? ''),
            trailing: ElevatedButton(
              onPressed: _pickDateTime,
              child: Text(_selectedDateTime == null ? 'Pick time' : _selectedDateTime.toString()),
            ),
          ),
          Expanded(
            child: ListView.builder(
              itemCount: _apps.length,
              itemBuilder: (context, index) {
                final app = _apps[index] as ApplicationWithIcon;
                return ListTile(
                  leading: Image.memory(app.icon, width: 40, height: 40),
                  title: Text(app.appName),
                  subtitle: Text(app.packageName),
                  selected: _selectedApp?.packageName == app.packageName,
                  onTap: () => setState(() => _selectedApp = app),
                );
              },
            ),
          ),
          Padding(
            padding: EdgeInsets.all(12.0),
            child: ElevatedButton(
              onPressed: _lockSelectedApp,
              child: Text('Lock App'),
            ),
          ),
        ],
      ),
    );
  }
}
