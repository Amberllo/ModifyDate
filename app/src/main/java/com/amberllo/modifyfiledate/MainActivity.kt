package com.amberllo.modifyfiledate
import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.provider.Settings
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.content.ContextCompat
import com.amberllo.modifyfiledate.ui.theme.ModifyFileDateTheme
import com.amberllo.modifyfiledate.utils.FileUtils

class MainActivity : ComponentActivity() {

//    private val storagePermissionLauncher = registerForActivityResult(
//        ActivityResultContracts.RequestPermission()
//    ) { granted ->
//        handlePermissionResult(granted)
//    }

    var currentDir:String = ""

    private fun requestStoragePermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            // Android 11+ 需要特殊处理
            if (Environment.isExternalStorageManager()) {
                setupApp()
            } else {
                try {
                    val intent = Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION)
                    intent.addCategory("android.intent.category.DEFAULT")
                    intent.data = Uri.parse("package:${packageName}")
                    startActivityForResult(intent, 100)
                } catch (e: Exception) {
                    val intent = Intent(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION)
                    startActivityForResult(intent, 100)
                }
            }
        } else {
            // Android 10 及以下使用传统方式
            manageStoragePermissionLauncher.launch(Manifest.permission.WRITE_EXTERNAL_STORAGE)
        }
    }

    // 对于 Android 10+，需要请求所有文件访问权限
    private val manageStoragePermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            setupApp()
        } else {
            Toast.makeText(this, "需要存储权限", Toast.LENGTH_LONG).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ModifyFileDateTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
        // 检查并请求权限
        if (!hasStoragePermission()) {
//            storagePermissionLauncher.launch(Manifest.permission.WRITE_EXTERNAL_STORAGE)
//            manageStoragePermissionLauncher.launch(Manifest.permission.WRITE_EXTERNAL_STORAGE)
            requestStoragePermission()
        } else {
            // 已经有权限，直接执行操作
            setupApp()
        }
    }

    private fun hasStoragePermission(): Boolean {
        return ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.WRITE_EXTERNAL_STORAGE,
        ) == PackageManager.PERMISSION_GRANTED
    }

    private fun handlePermissionResult(granted: Boolean) {
        if (granted) {
            setupApp()
        } else {
            // 权限被拒绝，可以显示提示或关闭应用
            Toast.makeText(this, "需要存储权限才能使用应用", Toast.LENGTH_LONG).show()
        }
    }

    private fun setupApp() {
        currentDir = FileUtils.getSdCard();
        // 应用初始化逻辑
        Toast.makeText(this, "应用初始化完成", Toast.LENGTH_SHORT).show()
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ModifyFileDateTheme {
        Greeting("Android")
    }
}