// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class RegisterUdfFunctionRequest extends TeaModel {
    /**
     * <p>The class name corresponding to the user-defined function.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>orderRank</p>
     */
    @NameInMap("className")
    public String className;

    /**
     * <p>The function name. It is generally the same as the class name, but you can specify a custom name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>orderRank</p>
     */
    @NameInMap("functionName")
    public String functionName;

    /**
     * <p>The name of the JAR or Python file corresponding to the user-defined function.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test-udf</p>
     */
    @NameInMap("udfArtifactName")
    public String udfArtifactName;

    public static RegisterUdfFunctionRequest build(java.util.Map<String, ?> map) throws Exception {
        RegisterUdfFunctionRequest self = new RegisterUdfFunctionRequest();
        return TeaModel.build(map, self);
    }

    public RegisterUdfFunctionRequest setClassName(String className) {
        this.className = className;
        return this;
    }
    public String getClassName() {
        return this.className;
    }

    public RegisterUdfFunctionRequest setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }
    public String getFunctionName() {
        return this.functionName;
    }

    public RegisterUdfFunctionRequest setUdfArtifactName(String udfArtifactName) {
        this.udfArtifactName = udfArtifactName;
        return this;
    }
    public String getUdfArtifactName() {
        return this.udfArtifactName;
    }

}
