package app.absentmotion.web
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.*
import androidx.compose.ui.window.ComposeViewport
import androidx.compose.ui.ExperimentalComposeUiApi
import kotlinx.browser.document
private val bg=Color(0xFF0B0D12)
private val panel=Color(0xFF151922)
private val accent=Color(0xFF9B7BFF)
private data class Track(val id:Int,val name:String)
@OptIn(ExperimentalComposeUiApi::class)
fun main() { ComposeViewport(document.body!!) {
 var unlocked by remember { mutableStateOf(false) }
 var password by remember { mutableStateOf("") }
 MaterialTheme(colorScheme=darkColorScheme(primary=accent,background=bg,surface=panel)) {
  if (unlocked) App() else Column(Modifier.fillMaxSize().background(bg).padding(24.dp), verticalArrangement=Arrangement.Center, horizontalAlignment=Alignment.CenterHorizontally) {
   Text("ABSENTMOTION", fontSize=28.sp, color=Color.White)
   Text("Private web build", color=Color.Gray)
   Spacer(Modifier.height(20.dp))
   OutlinedTextField(value=password,onValueChange={password=it},label={Text("Password")},singleLine=true)
   Spacer(Modifier.height(12.dp))
   Button(onClick={unlocked=password=="Spidey123"}) { Text("Enter") }
   Text("Access restricted",color=Color.Gray,fontSize=11.sp)
  }
 }
} }
@Composable private fun App() {
 var frame by remember { mutableFloatStateOf(0f) }
 var selected by remember { mutableIntStateOf(1) }
 var next by remember { mutableIntStateOf(4) }
 var tracks by remember { mutableStateOf(listOf(Track(1,"Composition"),Track(2,"Video 01"),Track(3,"Audio 01"))) }
 MaterialTheme(colorScheme=darkColorScheme(primary=accent,background=bg,surface=panel)) {
  Column(Modifier.fillMaxSize().background(bg).padding(12.dp)) {
   Row(verticalAlignment=Alignment.CenterVertically) { Text("ABSENTMOTION",fontSize=20.sp); Spacer(Modifier.weight(1f)); Text("WEB PORT · EXPERIMENTAL",color=Color.Gray,fontSize=10.sp); Button(onClick={val n=next++;tracks=tracks+Track(n,"Layer $n")}) { Text("+ Layer") } }
   Spacer(Modifier.height(12.dp))
   Row(Modifier.weight(1f).fillMaxWidth()) {
    Column(Modifier.weight(.22f).fillMaxHeight().background(panel).padding(10.dp)) { Text("PROJECT"); Text("Untitled · 1080×1920"); Spacer(Modifier.height(20.dp)); Text("MEDIA"); Button(onClick={}) { Text("Import") }; Text("Decoder pending"); Spacer(Modifier.height(20.dp)); Text("TOOLS"); listOf("Transform","Effects","Keyframes","Masks","Audio").forEach { Text(it,Modifier.padding(8.dp)) } }
    Column(Modifier.weight(.56f).fillMaxHeight().background(Color(0xFF11151D)).padding(10.dp)) { Text("PREVIEW"); Box(Modifier.weight(1f).fillMaxWidth(),contentAlignment=Alignment.Center) { Box(Modifier.fillMaxHeight(.9f).aspectRatio(9f/16f).background(Color.Black),contentAlignment=Alignment.Center) { Text("AbsentMotion\nWeb Engine",color=Color.Gray) } }; Text("Frame ${frame.toInt()}") }
    Column(Modifier.weight(.22f).fillMaxHeight().background(panel).padding(10.dp)) { Text("PROPERTIES"); Text(tracks.firstOrNull{it.id==selected}?.name ?: "No layer"); Text("Position"); Text("Scale"); Text("Opacity"); Text("Keyframes pending") }
   }
   Spacer(Modifier.height(12.dp)); Column(Modifier.fillMaxWidth().height(220.dp).background(panel).padding(10.dp)) { Text("TIMELINE · ${tracks.size} layers"); Slider(value=frame,onValueChange={frame=it},valueRange=0f..300f); LazyColumn { items(tracks) { t -> Row(Modifier.fillMaxWidth().padding(4.dp).background(if(selected==t.id) Color(0xFF30384A) else Color.Transparent).clickable{selected=t.id}.padding(8.dp)) { Text(t.name); Spacer(Modifier.width(20.dp)); Text("━━━━━━━━━━━━━━━━",color=accent) } } } }
  }
 }
}
