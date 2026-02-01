class LockedApp {
  final String packageName;
  final int unlockTimestamp;

  LockedApp({required this.packageName, required this.unlockTimestamp});

  Map<String, dynamic> toJson() => {
        'packageName': packageName,
        'unlockTimestamp': unlockTimestamp,
      };

  static LockedApp? fromJson(Map<String, dynamic>? json) {
    if (json == null) return null;
    return LockedApp(
      packageName: json['packageName'],
      unlockTimestamp: json['unlockTimestamp'],
    );
  }
}
