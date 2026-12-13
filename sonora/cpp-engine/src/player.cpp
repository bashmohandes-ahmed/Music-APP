#include "sonora/player.hpp"
#include <algorithm>
namespace sonora {
void Player::setQueue(std::vector<Track> tracks){queue_=std::move(tracks);index_=0;position_=0;state_=State::Stopped;}
bool Player::play(){if(queue_.empty())return false;state_=State::Playing;return true;}
void Player::pause(){if(state_==State::Playing)state_=State::Paused;}
void Player::stop(){state_=State::Stopped;position_=0;}
bool Player::next(){if(queue_.empty()||index_+1>=queue_.size())return false;++index_;position_=0;state_=State::Playing;return true;}
bool Player::previous(){if(queue_.empty()||index_==0)return false;--index_;position_=0;state_=State::Playing;return true;}
int Player::seek(int seconds){if(!current()){position_=0;return position_;}position_=std::clamp(seconds,0,current()->durationSeconds);return position_;}
int Player::setVolume(int percent){volume_=std::clamp(percent,0,100);return volume_;}
State Player::state()const{return state_;} int Player::position()const{return position_;} int Player::volume()const{return volume_;}
const Track* Player::current()const{return queue_.empty()?nullptr:&queue_[index_];}
std::size_t Player::queueSize()const{return queue_.size();}
}
