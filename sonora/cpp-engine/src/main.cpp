#include "sonora/player.hpp"
#include <iostream>
int main(){
 sonora::Player player;
 player.setQueue({{"s1","Midnight City",244},{"s2","Sunset Lover",210}});
 player.play(); player.seek(42);
 std::cout<<"SONORA C++ Playback Core\n";
 if(player.current()) std::cout<<"Now playing: "<<player.current()->title<<" @ "<<player.position()<<"s\n";
 player.next();
 if(player.current()) std::cout<<"Next track: "<<player.current()->title<<"\n";
 return 0;
}
