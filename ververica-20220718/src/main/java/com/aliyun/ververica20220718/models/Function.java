// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class Function extends TeaModel {
    /**
     * <p>The name of the function implementation class.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>com.example.flink.MyFunction</p>
     */
    @NameInMap("className")
    public String className;

    /**
     * <p>The description of the function.</p>
     * 
     * <strong>example:</strong>
     * <p>Custom function description</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>FUNCTION_LANGUAGE_INVALID: <code>FUNCTION_LANGUAGE_INVALID = 0;</code>, FUNCTION_LANGUAGE_JAVA: <code>FUNCTION_LANGUAGE_JAVA = 1;</code>, FUNCTION_LANGUAGE_SCALA: <code>FUNCTION_LANGUAGE_SCALA = 2;</code>, FUNCTION_LANGUAGE_PYTHON: <code>FUNCTION_LANGUAGE_PYTHON = 3;</code></p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>FUNCTION_LANGUAGE_JAVA</p>
     */
    @NameInMap("functionLanguage")
    public String functionLanguage;

    /**
     * <p>FUNCTION_TYPE_INVALID: <code>FUNCTION_TYPE_INVALID = 0;</code>, FUNCTION_TYPE_FLINK: <code>FUNCTION_TYPE_FLINK = 1;</code>, FUNCTION_TYPE_UNKNOWN_EXTERNAL: <code>FUNCTION_TYPE_UNKNOWN_EXTERNAL = 2;</code></p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>FUNCTION_TYPE_FLINK</p>
     */
    @NameInMap("functionType")
    public String functionType;

    /**
     * <p>The timestamp of the last modification of the function.</p>
     * 
     * <strong>example:</strong>
     * <p>1794225600000</p>
     */
    @NameInMap("gmtModified")
    public Long gmtModified;

    /**
     * <p>The name of the function.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>myFunction</p>
     */
    @NameInMap("name")
    public String name;

    public static Function build(java.util.Map<String, ?> map) throws Exception {
        Function self = new Function();
        return TeaModel.build(map, self);
    }

    public Function setClassName(String className) {
        this.className = className;
        return this;
    }
    public String getClassName() {
        return this.className;
    }

    public Function setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public Function setFunctionLanguage(String functionLanguage) {
        this.functionLanguage = functionLanguage;
        return this;
    }
    public String getFunctionLanguage() {
        return this.functionLanguage;
    }

    public Function setFunctionType(String functionType) {
        this.functionType = functionType;
        return this;
    }
    public String getFunctionType() {
        return this.functionType;
    }

    public Function setGmtModified(Long gmtModified) {
        this.gmtModified = gmtModified;
        return this;
    }
    public Long getGmtModified() {
        return this.gmtModified;
    }

    public Function setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

}
