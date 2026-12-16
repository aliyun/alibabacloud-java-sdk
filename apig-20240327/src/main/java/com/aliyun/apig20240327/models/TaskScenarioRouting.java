// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class TaskScenarioRouting extends TeaModel {
    /**
     * <p>The fallback model. This field is required when routing by task scenario. The system automatically binds it to the internal other option.</p>
     */
    @NameInMap("fallbackModel")
    public TaskScenarioRoutingFallbackModel fallbackModel;

    /**
     * <p>The custom categories for task scenario-based routing. Specify 1 to 10 categories.</p>
     */
    @NameInMap("scenarios")
    public java.util.List<TaskScenarioRoutingScenarios> scenarios;

    public static TaskScenarioRouting build(java.util.Map<String, ?> map) throws Exception {
        TaskScenarioRouting self = new TaskScenarioRouting();
        return TeaModel.build(map, self);
    }

    public TaskScenarioRouting setFallbackModel(TaskScenarioRoutingFallbackModel fallbackModel) {
        this.fallbackModel = fallbackModel;
        return this;
    }
    public TaskScenarioRoutingFallbackModel getFallbackModel() {
        return this.fallbackModel;
    }

    public TaskScenarioRouting setScenarios(java.util.List<TaskScenarioRoutingScenarios> scenarios) {
        this.scenarios = scenarios;
        return this;
    }
    public java.util.List<TaskScenarioRoutingScenarios> getScenarios() {
        return this.scenarios;
    }

    public static class TaskScenarioRoutingFallbackModel extends TeaModel {
        /**
         * <p>The model name. This field is required when a target is specified. For Bring Your Own Key (BYOK), enter the model name in the service. For system targets, enter the systemModelName from the catalog.</p>
         * 
         * <strong>example:</strong>
         * <p>system/qwen-economy</p>
         */
        @NameInMap("modelName")
        public String modelName;

        /**
         * <p>The provider. For system targets, set this parameter to aigw-system-default and specify the system alias in modelName. The alias is resolved to the actual execution model during publishing. Specify either this parameter or serviceId.</p>
         * 
         * <strong>example:</strong>
         * <p>aigw-system-default</p>
         */
        @NameInMap("provider")
        public String provider;

        /**
         * <p>The ID of the AI service to which the BYOK model belongs. Specify either this parameter or provider.</p>
         * 
         * <strong>example:</strong>
         * <p>svc-0123456789abcdef0123</p>
         */
        @NameInMap("serviceId")
        public String serviceId;

        public static TaskScenarioRoutingFallbackModel build(java.util.Map<String, ?> map) throws Exception {
            TaskScenarioRoutingFallbackModel self = new TaskScenarioRoutingFallbackModel();
            return TeaModel.build(map, self);
        }

        public TaskScenarioRoutingFallbackModel setModelName(String modelName) {
            this.modelName = modelName;
            return this;
        }
        public String getModelName() {
            return this.modelName;
        }

        public TaskScenarioRoutingFallbackModel setProvider(String provider) {
            this.provider = provider;
            return this;
        }
        public String getProvider() {
            return this.provider;
        }

        public TaskScenarioRoutingFallbackModel setServiceId(String serviceId) {
            this.serviceId = serviceId;
            return this;
        }
        public String getServiceId() {
            return this.serviceId;
        }

    }

    public static class TaskScenarioRoutingScenariosTarget extends TeaModel {
        /**
         * <p>The model name. This field is required when a target is specified. For Bring Your Own Key (BYOK), enter the model name in the service. For system targets, enter the systemModelName from the catalog.</p>
         * 
         * <strong>example:</strong>
         * <p>system/qwen-economy</p>
         */
        @NameInMap("modelName")
        public String modelName;

        /**
         * <p>The provider. For system targets, set this parameter to aigw-system-default and specify the system alias in modelName. The alias is resolved to the actual execution model during publishing. Specify either this parameter or serviceId.</p>
         * 
         * <strong>example:</strong>
         * <p>aigw-system-default</p>
         */
        @NameInMap("provider")
        public String provider;

        /**
         * <p>The ID of the AI service to which the BYOK model belongs. Specify either this parameter or provider.</p>
         * 
         * <strong>example:</strong>
         * <p>svc-0123456789abcdef0123</p>
         */
        @NameInMap("serviceId")
        public String serviceId;

        public static TaskScenarioRoutingScenariosTarget build(java.util.Map<String, ?> map) throws Exception {
            TaskScenarioRoutingScenariosTarget self = new TaskScenarioRoutingScenariosTarget();
            return TeaModel.build(map, self);
        }

        public TaskScenarioRoutingScenariosTarget setModelName(String modelName) {
            this.modelName = modelName;
            return this;
        }
        public String getModelName() {
            return this.modelName;
        }

        public TaskScenarioRoutingScenariosTarget setProvider(String provider) {
            this.provider = provider;
            return this;
        }
        public String getProvider() {
            return this.provider;
        }

        public TaskScenarioRoutingScenariosTarget setServiceId(String serviceId) {
            this.serviceId = serviceId;
            return this;
        }
        public String getServiceId() {
            return this.serviceId;
        }

    }

    public static class TaskScenarioRoutingScenarios extends TeaModel {
        /**
         * <p>The category code. This field is required. The code must be 1 to 20 characters in length and cannot be the reserved value other.</p>
         * 
         * <strong>example:</strong>
         * <p>refund</p>
         */
        @NameInMap("code")
        public String code;

        /**
         * <p>The category description. This field is required. The description must be 1 to 100 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Apply for a refund, return items, or check refund progress</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The target execution model bound to the custom category. This field is required.</p>
         */
        @NameInMap("target")
        public TaskScenarioRoutingScenariosTarget target;

        public static TaskScenarioRoutingScenarios build(java.util.Map<String, ?> map) throws Exception {
            TaskScenarioRoutingScenarios self = new TaskScenarioRoutingScenarios();
            return TeaModel.build(map, self);
        }

        public TaskScenarioRoutingScenarios setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public TaskScenarioRoutingScenarios setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public TaskScenarioRoutingScenarios setTarget(TaskScenarioRoutingScenariosTarget target) {
            this.target = target;
            return this;
        }
        public TaskScenarioRoutingScenariosTarget getTarget() {
            return this.target;
        }

    }

}
