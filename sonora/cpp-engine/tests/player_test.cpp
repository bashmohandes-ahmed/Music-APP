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
 // Boundary behaviour: negative seek clamps to 0, next at end of queue fails,
 // pause while stopped is a no-op, empty queue has no current track.
 sonora::Player q;
 assert(q.current()==nullptr); assert(q.seek(10)==0); assert(!q.next());
 q.setQueue({{"1","Only",60}});
 q.pause(); assert(q.state()==sonora::State::Stopped);
 assert(q.play()); assert(q.seek(-30)==0); assert(!q.next());
 assert(q.current()->id=="1");
}
