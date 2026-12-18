// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class ProfileSpec extends TeaModel {
    /**
     * <p>The collection modules. Default value: cpu-stack and gpu-kernel. Module names are case-sensitive and must be unique within the same request. If gpu-kernel is not specified, CMS adds the default gpu-kernel configuration.</p>
     */
    @NameInMap("Modules")
    public java.util.List<ProfileSpecModules> modules;

    /**
     * <p>The continuous capture window, in seconds. Valid values: 5 to 300. Default value: 30.</p>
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
         * <p>The name of the module parameter. Parameter names must be unique within the same module.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>backend</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The value of the module parameter, specified as a string based on the parameter name. For backend, valid values are NonCupti and CuptiCoolBPF. Default value: NonCupti. For cudaGraphEnabled, valid values are true and false. Default value: false. If this parameter is set to true, you must specify CuptiCoolBPF for backend. For samplingFrequency, valid values are integers from 1 to 1000, and the Hz suffix is supported. Default value: 100. For samplingProbability, valid values are integers from 0 to 100. Default value: 10. This parameter is used only for the NonCupti backend.</p>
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
         * <p>The name of the collection module. Valid values: gpucuda-metric, cpu-stack, and gpu-kernel. GpuKernel is an alias for gpu-kernel.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>gpu-kernel</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The parameters for the gpu-kernel module.</p>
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
