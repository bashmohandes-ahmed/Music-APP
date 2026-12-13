#pragma once
#include <cstddef>
#include <string>
#include <vector>
namespace sonora {
struct Track { std::string id; std::string title; int durationSeconds; };
enum class State { Stopped, Playing, Paused };
class Player {
 public:
  void setQueue(std::vector<Track> tracks);
  bool play(); void pause(); void stop(); bool next(); bool previous();
  int seek(int seconds); int setVolume(int percent);
  State state() const; int position() const; int volume() const;
  const Track* current() const; std::size_t queueSize() const;
 private:
  std::vector<Track> queue_; std::size_t index_{0}; State state_{State::Stopped};
  int position_{0}; int volume_{70};
};
}
