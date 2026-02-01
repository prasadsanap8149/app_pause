import 'dart:async';
import 'package:flutter/services.dart';

class PlatformService {
  static const MethodChannel _channel = MethodChannel('app_locker');

  static Future<void> init() async {
    // Nothing for now, but keep for future initialization
  }

  static Future<void> lockApp(String packageName, int unlockTimestamp) async {
    await _channel.invokeMethod('lockApp', {
      'packageName': packageName,
      'unlockTimestamp': unlockTimestamp,
    });
  }

  static Future<void> openOverlayPermission() async {
    await _channel.invokeMethod('openOverlayPermission');
  }

  static Future<void> openUsagePermission() async {
    await _channel.invokeMethod('openUsagePermission');
  }

  static Future<void> openAccessibilitySettings() async {
    await _channel.invokeMethod('openAccessibilitySettings');
  }
}
