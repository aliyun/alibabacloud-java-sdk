// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAclAuthInfoRequest extends TeaModel {
    /**
     * <p>The operation to be checked. Valid values: SELECT and DESCRIBE.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>SELECT</p>
     */
    @NameInMap("actionType")
    public String actionType;

    /**
     * <p>The array of object names for which permissions need to be checked. The objects in the array must belong to the same project, schema, and object type.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;sales_daily&quot;]</p>
     */
    @NameInMap("body")
    public java.util.List<String> body;

    /**
     * <p>The object type to be checked. Valid values: TABLE, FUNCTION, and RESOURCE.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>TABLE</p>
     */
    @NameInMap("objectType")
    public String objectType;

    /**
     * <p>The name of the schema to which the object belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("schemaName")
    public String schemaName;

    public static GetAclAuthInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAclAuthInfoRequest self = new GetAclAuthInfoRequest();
        return TeaModel.build(map, self);
    }

    public GetAclAuthInfoRequest setActionType(String actionType) {
        this.actionType = actionType;
        return this;
    }
    public String getActionType() {
        return this.actionType;
    }

    public GetAclAuthInfoRequest setBody(java.util.List<String> body) {
        this.body = body;
        return this;
    }
    public java.util.List<String> getBody() {
        return this.body;
    }

    public GetAclAuthInfoRequest setObjectType(String objectType) {
        this.objectType = objectType;
        return this;
    }
    public String getObjectType() {
        return this.objectType;
    }

    public GetAclAuthInfoRequest setSchemaName(String schemaName) {
        this.schemaName = schemaName;
        return this;
    }
    public String getSchemaName() {
        return this.schemaName;
    }

}
