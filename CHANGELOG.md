# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](http://keepachangelog.com/en/1.0.0/)
and this project adheres to [Semantic Versioning](http://semver.org/spec/v2.0.0.html).

## 3.0.0 - 2026-12-17

### Changed
- **Breaking:** Params set with `param()` on a resource now only apply to the next request and are cleared afterwards, instead of being kept for every following request
- Upgraded OkHttp from 4.x to 5.x (now depends on `okhttp-jvm`)
- Upgraded Gson from 2.8.6 to 2.15.0
- Compiled with `--release 8`, so the library is guaranteed to run on Java 8 and newer
- Publishing now goes through the Maven Central Portal
- Updated dependencies


## 1.0.0 - 2020-02-11

### Added
- Added support for new v2.6 Public API Endpoints. See https://api.ark.dev

### Changed
- Updated dependencies

## 0.1.4 - 2019-10-07

### Removed
- ARK V1 legacy API support


### Changed
- Updated dependencies


## 0.1.3 - 2019-25-04

### Fixed
- Adjusted the JSON to Java Object conversion to support stricter incoming validation on the core.

## 0.1.2 - 2018-12-10

### Changed
- Create transaction with a list instead of a map

## 0.1.1 - 2018-12-10

### Fixed:
- Set `API-Version` instead of `version` on client
- Correctly set request headers

## 0.1.0 - 2018-10-08
- Initial Release
