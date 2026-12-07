// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetMatrixByParserTypeAndIdRequest extends TeaModel {
    /**
     * <p>The legacy authentication parameter. You do not need to specify an AccessKey ID in this field for the current operation.</p>
     * 
     * <strong>example:</strong>
     * <p>accessId</p>
     */
    @NameInMap("accessId")
    public String accessId;

    /**
     * <p>The legacy authentication parameter. You do not need to specify an AccessKey secret in this field for the current operation.</p>
     * 
     * <strong>example:</strong>
     * <p>accessKey</p>
     */
    @NameInMap("accessKey")
    public String accessKey;

    /**
     * <p>The legacy authentication parameter. This parameter is optional because the current operation uses the request identity to access the job instance.</p>
     * 
     * <strong>example:</strong>
     * <p>BEARER_TOKEN</p>
     */
    @NameInMap("authType")
    public String authType;

    /**
     * <p>The extended query parameters. Use a JSON object where both keys and values are strings. If omitted, an empty object is used.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("extendParams")
    public java.util.Map<String, String> extendParams;

    /**
     * <p>The MaxCompute service registration endpoint.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://service.cn-hangzhou.maxcompute.aliyun.com/api">https://service.cn-hangzhou.maxcompute.aliyun.com/api</a></p>
     */
    @NameInMap("h")
    public String h;

    /**
     * <p>The instance ID. This query parameter is optional because the value is obtained from the instance path parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>20261204000000000example</p>
     */
    @NameInMap("instanceId")
    public String instanceId;

    /**
     * <p>The project name. This query parameter is optional because the value is obtained from the project path parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>example_project</p>
     */
    @NameInMap("projectName")
    public String projectName;

    /**
     * <p>The list of subkeys used by the selected LogView data item. If omitted, an empty list is used.</p>
     * 
     * <strong>example:</strong>
     * <p>[]</p>
     */
    @NameInMap("subkeys")
    public java.util.List<String> subkeys;

    /**
     * <p>The legacy authentication parameter. You do not need to specify a token in this field for the current operation.</p>
     * 
     * <strong>example:</strong>
     * <p>token</p>
     */
    @NameInMap("token")
    public String token;

    /**
     * <p>The legacy account identifier. This parameter is optional because the current operation uses the request identity.</p>
     * 
     * <strong>example:</strong>
     * <p>yunKp</p>
     */
    @NameInMap("yunKp")
    public String yunKp;

    public static GetMatrixByParserTypeAndIdRequest build(java.util.Map<String, ?> map) throws Exception {
        GetMatrixByParserTypeAndIdRequest self = new GetMatrixByParserTypeAndIdRequest();
        return TeaModel.build(map, self);
    }

    public GetMatrixByParserTypeAndIdRequest setAccessId(String accessId) {
        this.accessId = accessId;
        return this;
    }
    public String getAccessId() {
        return this.accessId;
    }

    public GetMatrixByParserTypeAndIdRequest setAccessKey(String accessKey) {
        this.accessKey = accessKey;
        return this;
    }
    public String getAccessKey() {
        return this.accessKey;
    }

    public GetMatrixByParserTypeAndIdRequest setAuthType(String authType) {
        this.authType = authType;
        return this;
    }
    public String getAuthType() {
        return this.authType;
    }

    public GetMatrixByParserTypeAndIdRequest setExtendParams(java.util.Map<String, String> extendParams) {
        this.extendParams = extendParams;
        return this;
    }
    public java.util.Map<String, String> getExtendParams() {
        return this.extendParams;
    }

    public GetMatrixByParserTypeAndIdRequest setH(String h) {
        this.h = h;
        return this;
    }
    public String getH() {
        return this.h;
    }

    public GetMatrixByParserTypeAndIdRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public GetMatrixByParserTypeAndIdRequest setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

    public GetMatrixByParserTypeAndIdRequest setSubkeys(java.util.List<String> subkeys) {
        this.subkeys = subkeys;
        return this;
    }
    public java.util.List<String> getSubkeys() {
        return this.subkeys;
    }

    public GetMatrixByParserTypeAndIdRequest setToken(String token) {
        this.token = token;
        return this;
    }
    public String getToken() {
        return this.token;
    }

    public GetMatrixByParserTypeAndIdRequest setYunKp(String yunKp) {
        this.yunKp = yunKp;
        return this;
    }
    public String getYunKp() {
        return this.yunKp;
    }

}
