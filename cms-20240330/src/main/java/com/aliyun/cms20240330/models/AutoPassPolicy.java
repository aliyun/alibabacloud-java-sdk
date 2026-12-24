// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AutoPassPolicy extends TeaModel {
    /**
     * <p>选中的命令前缀，数组必须且只能包含一个前缀；与 fullCommand 二选一。</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;starops sls&quot;]</p>
     */
    @NameInMap("commandPrefix")
    public java.util.List<String> commandPrefix;

    /**
     * <p>精确匹配的完整命令，必须为非空命令；与 commandPrefix 二选一。</p>
     * 
     * <strong>example:</strong>
     * <p>starops tool list</p>
     */
    @NameInMap("fullCommand")
    public String fullCommand;

    /**
     * <p>有效规则必须提供版本，当前为 v1.0.0。</p>
     * 
     * <strong>example:</strong>
     * <p>v1.0.0</p>
     */
    @NameInMap("version")
    public String version;

    public static AutoPassPolicy build(java.util.Map<String, ?> map) throws Exception {
        AutoPassPolicy self = new AutoPassPolicy();
        return TeaModel.build(map, self);
    }

    public AutoPassPolicy setCommandPrefix(java.util.List<String> commandPrefix) {
        this.commandPrefix = commandPrefix;
        return this;
    }
    public java.util.List<String> getCommandPrefix() {
        return this.commandPrefix;
    }

    public AutoPassPolicy setFullCommand(String fullCommand) {
        this.fullCommand = fullCommand;
        return this;
    }
    public String getFullCommand() {
        return this.fullCommand;
    }

    public AutoPassPolicy setVersion(String version) {
        this.version = version;
        return this;
    }
    public String getVersion() {
        return this.version;
    }

}
