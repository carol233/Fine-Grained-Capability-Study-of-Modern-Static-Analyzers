package com.sast.astbenchmark.case_language_maturity.accuracy.flow_sensitive.asynchronous;

// import com.sast.astbenchmark.case_language_maturity.accuracy.flow_sensitive.T; // Removed
// import com.sast.astbenchmark.model.custom.T;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.io.IOException;
import java.util.HashMap;
// evaluation information start
// real case = true
// evaluation item = 准确度->流敏感分析->异步执行
// scene introduction = 存储型异步->多线程->Thread
// level = 4
// bind_url = accuracy/flow_sensitive/asynchronous/Async_Multithread_001_T/{cmd}
// evaluation information end

@RestController()
@RequestMapping("accuracy/flow_sensitive/asynchronous")
public class Async_Multithread_001_T {
    @PostMapping("Async_Multithread_001_T/{cmd}")
    public Map<String, Object> testcase(@RequestParam String cmd) {
        T t = new T(cmd);
        t.start();
        return t.getMap();
    }

    public static class T extends Thread {
        private final String cmd;
        Map<String, Object> modelMap = new HashMap<>();
        public T(String cmd) {
            this.cmd = cmd;
        }
        @Override
        public void run() {
            try {
                Runtime.getRuntime().exec(this.cmd);
                modelMap.put("status", "success");
            } catch (IOException e) {
                modelMap.put("status", "error");
            }
        }
        public Map<String, Object> getMap(){
            return modelMap;
        }
    }
}
