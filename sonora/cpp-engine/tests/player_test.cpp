#include "sonora/player.hpp"
#include <cassert>
int main(){
 sonora::Player p;
 assert(!p.play());
 p.setQueue({{"1","First",100},{"2","Second",200}});
 assert(p.queueSize()==2); assert(p.play());
 assert(p.state()==sonora::State::Playing);
 p.pause(); assert(p.state()==sonora::State::Paused);
 assert(p.seek(150)==100); assert(p.next());
 assert(p.current()->id=="2"); assert(p.seek(250)==200);
 assert(p.setVolume(120)==100); assert(p.setVolume(-5)==0);
 assert(p.previous()); assert(p.current()->id=="1");
 p.stop(); assert(p.position()==0); assert(!p.previous());
}
