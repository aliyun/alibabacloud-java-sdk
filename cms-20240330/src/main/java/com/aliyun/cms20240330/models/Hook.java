// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class Hook extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("debug")
    public Boolean debug;

    /**
     * <strong>example:</strong>
     * <p>检查工具调用中的命令是否安全。</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>仅为 true 时执行；未配置时不启用。</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("enable")
    public Boolean enable;

    /**
     * <p>每个 Hook 仅处理一个事件。</p>
     * 
     * <strong>example:</strong>
     * <p>ToolStart</p>
     */
    @NameInMap("event")
    public String event;

    /**
     * <p>配置该 Hook 的同步执行、总超时、重试次数和非法返回值处理策略。</p>
     */
    @NameInMap("execution")
    public HookExecution execution;

    /**
     * <p>为 true 时，Hook 调用事件不发送给前端，无论是否开启 debug。</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("invisible")
    public Boolean invisible;

    /**
     * <p>仅 ToolStart、ToolEnd 按实际工具名称精确匹配，支持 Read、Write、Bash、Edit 等工具名称，不支持通配符；空数组不限制工具，其他事件忽略此字段。</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;Read&quot;,&quot;Write&quot;,&quot;Bash&quot;,&quot;Edit&quot;]</p>
     */
    @NameInMap("match")
    public java.util.List<String> match;

    /**
     * <p>仅允许数字、英文字母、下划线和连字符，不能为空；同名 Hook 仍按列表顺序独立执行。</p>
     * 
     * <strong>example:</strong>
     * <p>command-guard</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <strong>example:</strong>
     * <p>v1</p>
     */
    @NameInMap("schemaVersion")
    public String schemaVersion;

    /**
     * <p>all 表示 Chat 和 Mission；chat 或 mission 表示仅对应场景生效。</p>
     * 
     * <strong>example:</strong>
     * <p>all</p>
     */
    @NameInMap("scope")
    public String scope;

    public static Hook build(java.util.Map<String, ?> map) throws Exception {
        Hook self = new Hook();
        return TeaModel.build(map, self);
    }

    public Hook setDebug(Boolean debug) {
        this.debug = debug;
        return this;
    }
    public Boolean getDebug() {
        return this.debug;
    }

    public Hook setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public Hook setEnable(Boolean enable) {
        this.enable = enable;
        return this;
    }
    public Boolean getEnable() {
        return this.enable;
    }

    public Hook setEvent(String event) {
        this.event = event;
        return this;
    }
    public String getEvent() {
        return this.event;
    }

    public Hook setExecution(HookExecution execution) {
        this.execution = execution;
        return this;
    }
    public HookExecution getExecution() {
        return this.execution;
    }

    public Hook setInvisible(Boolean invisible) {
        this.invisible = invisible;
        return this;
    }
    public Boolean getInvisible() {
        return this.invisible;
    }

    public Hook setMatch(java.util.List<String> match) {
        this.match = match;
        return this;
    }
    public java.util.List<String> getMatch() {
        return this.match;
    }

    public Hook setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public Hook setSchemaVersion(String schemaVersion) {
        this.schemaVersion = schemaVersion;
        return this;
    }
    public String getSchemaVersion() {
        return this.schemaVersion;
    }

    public Hook setScope(String scope) {
        this.scope = scope;
        return this;
    }
    public String getScope() {
        return this.scope;
    }

    public static class HookExecution extends TeaModel {
        /**
         * <p>重试后 Handler 返回值仍不合法时，按 allow 或 reject 处理。</p>
         * 
         * <strong>example:</strong>
         * <p>allow</p>
         */
        @NameInMap("failResult")
        public String failResult;

        /**
         * <p>prompt 类型为提示词，bash 类型为 Bash 脚本，python3 类型为 Python 3 脚本，hint 类型为直接追加到上下文的文本；这四种类型必须提供非空 UTF-8 文本。</p>
         * 
         * <strong>example:</strong>
         * <p>检查当前工具调用是否安全。</p>
         */
        @NameInMap("instruction")
        public String instruction;

        /**
         * <p>失败后的额外尝试次数，取值范围为 0–3 次。</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("maxRetry")
        public Long maxRetry;

        /**
         * <p>超时范围为 1–30 秒，该 Hook 的全部尝试与等待共用此超时。</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("timeoutSeconds")
        public Long timeoutSeconds;

        /**
         * <p>仅支持 prompt、bash、python3 和 hint。</p>
         * 
         * <strong>example:</strong>
         * <p>prompt</p>
         */
        @NameInMap("type")
        public String type;

        public static HookExecution build(java.util.Map<String, ?> map) throws Exception {
            HookExecution self = new HookExecution();
            return TeaModel.build(map, self);
        }

        public HookExecution setFailResult(String failResult) {
            this.failResult = failResult;
            return this;
        }
        public String getFailResult() {
            return this.failResult;
        }

        public HookExecution setInstruction(String instruction) {
            this.instruction = instruction;
            return this;
        }
        public String getInstruction() {
            return this.instruction;
        }

        public HookExecution setMaxRetry(Long maxRetry) {
            this.maxRetry = maxRetry;
            return this;
        }
        public Long getMaxRetry() {
            return this.maxRetry;
        }

        public HookExecution setTimeoutSeconds(Long timeoutSeconds) {
            this.timeoutSeconds = timeoutSeconds;
            return this;
        }
        public Long getTimeoutSeconds() {
            return this.timeoutSeconds;
        }

        public HookExecution setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
