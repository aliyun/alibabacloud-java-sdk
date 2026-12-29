// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20220616.models;

import com.aliyun.tea.*;

public class UpdateWhiteRuleListRequest extends TeaModel {
    /**
     * <p>The alert whitelist rule. Encode the following content as a JSON string.</p>
     * <ul>
     * <li>To update an existing rule, set WhiteRuleId to the ID of the existing rule and set Expression to a single expression object. You can use the Expression object returned by DescribeWhiteRuleList and retain the capitalization of fields such as Logic and Conditions.</li>
     * <li>To create a rule, set WhiteRuleId to 0 and set Expression to an array of rule objects. The expression field of each rule object contains an expression object.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Logic&quot;:&quot;1&quot;,&quot;Conditions&quot;:[{&quot;ItemId&quot;:1,&quot;Operator&quot;:&quot;=&quot;,&quot;IsNot&quot;:false,&quot;Left&quot;:{&quot;Value&quot;:&quot;ip&quot;,&quot;IsVar&quot;:true},&quot;Right&quot;:{&quot;Value&quot;:&quot;192.0.2.1&quot;,&quot;IsVar&quot;:false,&quot;Type&quot;:&quot;String&quot;}}]}</p>
     */
    @NameInMap("Expression")
    public String expression;

    /**
     * <p>The globally unique ID of the incident.</p>
     * 
     * <strong>example:</strong>
     * <p>85ea4241-798f-4684-a876-65d4f0c3****</p>
     */
    @NameInMap("IncidentUuid")
    public String incidentUuid;

    /**
     * <p>The region where the data management center for Threat Analysis is located. Select the region of the management center based on the region where your assets are located. Valid values:</p>
     * <ul>
     * <li>cn-hangzhou: Assets are located in the Chinese mainland and Hong Kong (China).</li>
     * <li>ap-southeast-1: Assets are located outside the Chinese mainland.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the user whose perspective the administrator switches to.</p>
     * 
     * <strong>example:</strong>
     * <p>113091674488****</p>
     */
    @NameInMap("RoleFor")
    public Long roleFor;

    /**
     * <p>The view type. Valid values:</p>
     * <ul>
     * <li>0: The view of the current Alibaba Cloud account.</li>
     * <li>1: The view of all accounts in the enterprise.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("RoleType")
    public Integer roleType;

    /**
     * <p>The unique ID of the whitelist rule.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123456789</p>
     */
    @NameInMap("WhiteRuleId")
    public Long whiteRuleId;

    public static UpdateWhiteRuleListRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateWhiteRuleListRequest self = new UpdateWhiteRuleListRequest();
        return TeaModel.build(map, self);
    }

    public UpdateWhiteRuleListRequest setExpression(String expression) {
        this.expression = expression;
        return this;
    }
    public String getExpression() {
        return this.expression;
    }

    public UpdateWhiteRuleListRequest setIncidentUuid(String incidentUuid) {
        this.incidentUuid = incidentUuid;
        return this;
    }
    public String getIncidentUuid() {
        return this.incidentUuid;
    }

    public UpdateWhiteRuleListRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public UpdateWhiteRuleListRequest setRoleFor(Long roleFor) {
        this.roleFor = roleFor;
        return this;
    }
    public Long getRoleFor() {
        return this.roleFor;
    }

    public UpdateWhiteRuleListRequest setRoleType(Integer roleType) {
        this.roleType = roleType;
        return this;
    }
    public Integer getRoleType() {
        return this.roleType;
    }

    public UpdateWhiteRuleListRequest setWhiteRuleId(Long whiteRuleId) {
        this.whiteRuleId = whiteRuleId;
        return this;
    }
    public Long getWhiteRuleId() {
        return this.whiteRuleId;
    }

}
