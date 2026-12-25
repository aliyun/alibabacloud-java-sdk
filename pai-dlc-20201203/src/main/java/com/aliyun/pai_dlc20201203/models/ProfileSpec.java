// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class ProfileSpec extends TeaModel {
    /**
     * <p>采集模块。省略时使用 cpu-stack 和 gpu-kernel。模块名称区分大小写，同一请求中不能重复。未指定 gpu-kernel 时，CMS 补齐默认的 gpu-kernel 配置。</p>
     */
    @NameInMap("Modules")
    public java.util.List<ProfileSpecModules> modules;

    /**
     * <p>Continuous 的采集窗口，单位为秒，范围为 5–300。省略时使用 30 秒。</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("WindowSeconds")
    public Integer windowSeconds;

    public static ProfileSpec build(java.util.Map<String, ?> map) throws Exception {
        ProfileSpec self = new ProfileSpec();
        return TeaModel.build(map, self);
    }

    public ProfileSpec setModules(java.util.List<ProfileSpecModules> modules) {
        this.modules = modules;
        return this;
    }
    public java.util.List<ProfileSpecModules> getModules() {
        return this.modules;
    }

    public ProfileSpec setWindowSeconds(Integer windowSeconds) {
        this.windowSeconds = windowSeconds;
        return this;
    }
    public Integer getWindowSeconds() {
        return this.windowSeconds;
    }

    public static class ProfileSpecModulesParams extends TeaModel {
        /**
         * <p>模块参数名称。同一模块内名称不能重复。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>backend</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>按参数名传字符串。backend 支持 NonCupti 和 CuptiCoolBPF，默认 NonCupti。cudaGraphEnabled 支持 true 和 false，默认 false，为 true 时须指定 CuptiCoolBPF。samplingFrequency 支持 1–1000 Hz 的整数，可带 Hz 后缀，默认 100。samplingProbability 支持 0–100 的整数，默认 10，仅 NonCupti 后端使用。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>NonCupti</p>
         */
        @NameInMap("Value")
        public String value;

        public static ProfileSpecModulesParams build(java.util.Map<String, ?> map) throws Exception {
            ProfileSpecModulesParams self = new ProfileSpecModulesParams();
            return TeaModel.build(map, self);
        }

        public ProfileSpecModulesParams setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public ProfileSpecModulesParams setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class ProfileSpecModules extends TeaModel {
        /**
         * <p>支持 gpucuda-metric、cpu-stack 和 gpu-kernel。GpuKernel 是 gpu-kernel 的别名。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>gpu-kernel</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>gpu-kernel 支持配置模块参数。</p>
         */
        @NameInMap("Params")
        public java.util.List<ProfileSpecModulesParams> params;

        public static ProfileSpecModules build(java.util.Map<String, ?> map) throws Exception {
            ProfileSpecModules self = new ProfileSpecModules();
            return TeaModel.build(map, self);
        }

        public ProfileSpecModules setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ProfileSpecModules setParams(java.util.List<ProfileSpecModulesParams> params) {
            this.params = params;
            return this;
        }
        public java.util.List<ProfileSpecModulesParams> getParams() {
            return this.params;
        }

    }

}
