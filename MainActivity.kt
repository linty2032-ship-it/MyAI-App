package com.myai.subtitlemaker
import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.view.Gravity
import android.widget.*
class MainActivity : Activity() {
 private lateinit var label: TextView
 private lateinit var editor: EditText
 override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState)
  val root=LinearLayout(this).apply { orientation=1; setPadding(22,28,22,22) }
  root.addView(TextView(this).apply { text="Subtitle Maker"; textSize=27f; gravity=Gravity.CENTER })
  label=TextView(this).apply { text="No media selected"; setPadding(0,16,0,12) }; root.addView(label)
  root.addView(Button(this).apply { text="Choose video / audio"; setOnClickListener { val i=Intent(Intent.ACTION_OPEN_DOCUMENT).apply { addCategory(Intent.CATEGORY_OPENABLE); type="*/*"; putExtra(Intent.EXTRA_MIME_TYPES,arrayOf("video/*","audio/*")) }; startActivityForResult(i,10) } })
  root.addView(TextView(this).apply { text="SRT editor"; textSize=18f; setPadding(0,16,0,8) })
  editor=EditText(this).apply { gravity=Gravity.TOP; minLines=12; textSize=15f; setText("1\\n00:00:01,000 --> 00:00:03,000\\n") }
  root.addView(editor,LinearLayout.LayoutParams(-1,0,1f))
  root.addView(Button(this).apply { text="Export SRT"; setOnClickListener { val i=Intent(Intent.ACTION_CREATE_DOCUMENT).apply { addCategory(Intent.CATEGORY_OPENABLE); type="application/x-subrip"; putExtra(Intent.EXTRA_TITLE,"subtitles.srt") }; startActivityForResult(i,11) } })
  setContentView(root)
 }
 @Deprecated("Compatibility callback") override fun onActivityResult(req:Int,res:Int,data:Intent?) { super.onActivityResult(req,res,data); if(res!=RESULT_OK || data?.data==null)return; val u=data.data!!; if(req==10) label.text="Selected: ${u.lastPathSegment}" else if(req==11) { contentResolver.openOutputStream(u)?.bufferedWriter(Charsets.UTF_8)?.use { it.write(editor.text.toString()) }; Toast.makeText(this,"SRT exported",Toast.LENGTH_SHORT).show() } }
}