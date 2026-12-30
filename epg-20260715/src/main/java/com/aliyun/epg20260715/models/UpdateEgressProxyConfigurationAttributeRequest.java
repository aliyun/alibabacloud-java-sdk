// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.epg20260715.models;

import com.aliyun.tea.*;

public class UpdateEgressProxyConfigurationAttributeRequest extends TeaModel {
    /**
     * <p>The client token that is used to ensure the idempotence of the request.</p>
     * <p>You can use the client to generate the value, but you must ensure that it is unique among different requests. The client token can contain only ASCII characters.</p>
     * <blockquote>
     * <p>Note If you do not specify this parameter, the system automatically uses the RequestId of the API request as the client token. The RequestId of each API request is different.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>5A2CFF0E-5718-45B5-9D4D-70B******</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The default actions to be executed in each effective phase (PreDns, PreRequest, and PostResponse) when traffic does not hit any rules.</p>
     */
    @NameInMap("DefaultRulePhaseActions")
    public UpdateEgressProxyConfigurationAttributeRequestDefaultRulePhaseActions defaultRulePhaseActions;

    /**
     * <p>The description of the egress proxy configuration. The description must be 2 to 256 characters in length, and can contain letters, digits, hyphens (-), forward slashes (/), periods (.), and underscores (_).</p>
     * 
     * <strong>example:</strong>
     * <p>testEpg</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>Specifies whether to perform only a dry run. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong>: performs a dry run and does not update the configuration. The system checks whether required parameters are specified, the request format, and service limits. If the request fails the dry run, an error is returned. If the request passes the dry run, the DryRunOperation error code is returned.</p>
     * </li>
     * <li><p><strong>false</strong> (default): performs a dry run and sends the request. If the request passes the dry run, an HTTP 2xx status code is returned and the operation is performed.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>The ID of the egress proxy configuration.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>epc-gw80d16a969933e7****</p>
     */
    @NameInMap("EgressProxyConfigurationId")
    public String egressProxyConfigurationId;

    /**
     * <p>The name of the egress proxy configuration. The name must be 2 to 128 characters in length, start with a letter or a Chinese character, and can contain digits, periods (.), underscores (_), and hyphens (-).</p>
     * 
     * <strong>example:</strong>
     * <p>testEpg</p>
     */
    @NameInMap("EgressProxyConfigurationName")
    public String egressProxyConfigurationName;

    /**
     * <p>The list of referenced egress proxy rule groups.</p>
     */
    @NameInMap("EgressProxyRuleGroups")
    public java.util.List<UpdateEgressProxyConfigurationAttributeRequestEgressProxyRuleGroups> egressProxyRuleGroups;

    public static UpdateEgressProxyConfigurationAttributeRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateEgressProxyConfigurationAttributeRequest self = new UpdateEgressProxyConfigurationAttributeRequest();
        return TeaModel.build(map, self);
    }

    public UpdateEgressProxyConfigurationAttributeRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public UpdateEgressProxyConfigurationAttributeRequest setDefaultRulePhaseActions(UpdateEgressProxyConfigurationAttributeRequestDefaultRulePhaseActions defaultRulePhaseActions) {
        this.defaultRulePhaseActions = defaultRulePhaseActions;
        return this;
    }
    public UpdateEgressProxyConfigurationAttributeRequestDefaultRulePhaseActions getDefaultRulePhaseActions() {
        return this.defaultRulePhaseActions;
    }

    public UpdateEgressProxyConfigurationAttributeRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateEgressProxyConfigurationAttributeRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public UpdateEgressProxyConfigurationAttributeRequest setEgressProxyConfigurationId(String egressProxyConfigurationId) {
        this.egressProxyConfigurationId = egressProxyConfigurationId;
        return this;
    }
    public String getEgressProxyConfigurationId() {
        return this.egressProxyConfigurationId;
    }

    public UpdateEgressProxyConfigurationAttributeRequest setEgressProxyConfigurationName(String egressProxyConfigurationName) {
        this.egressProxyConfigurationName = egressProxyConfigurationName;
        return this;
    }
    public String getEgressProxyConfigurationName() {
        return this.egressProxyConfigurationName;
    }

    public UpdateEgressProxyConfigurationAttributeRequest setEgressProxyRuleGroups(java.util.List<UpdateEgressProxyConfigurationAttributeRequestEgressProxyRuleGroups> egressProxyRuleGroups) {
        this.egressProxyRuleGroups = egressProxyRuleGroups;
        return this;
    }
    public java.util.List<UpdateEgressProxyConfigurationAttributeRequestEgressProxyRuleGroups> getEgressProxyRuleGroups() {
        return this.egressProxyRuleGroups;
    }

    public static class UpdateEgressProxyConfigurationAttributeRequestDefaultRulePhaseActions extends TeaModel {
        /**
         * <p>The default action to be executed in the PostResponse phase (after the response is returned) when traffic does not hit any rules. This phase supports only the Allow value (default), which allows the traffic.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Allow</p>
         */
        @NameInMap("PostResponse")
        public String postResponse;

        /**
         * <p>The default action to be executed in the PreDns phase (before DNS resolution) when traffic does not hit any rules. Valid values:</p>
         * <ul>
         * <li><p><strong>Allow</strong>: allows the traffic.</p>
         * </li>
         * <li><p><strong>Deny</strong>: denies the traffic.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Allow</p>
         */
        @NameInMap("PreDns")
        public String preDns;

        /**
         * <p>The default action to be executed in the PreRequest phase (before request forwarding) when traffic does not hit any rules. Valid values:</p>
         * <ul>
         * <li><p><strong>Allow</strong>: allows the traffic.</p>
         * </li>
         * <li><p><strong>Deny</strong>: denies the traffic.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Allow</p>
         */
        @NameInMap("PreRequest")
        public String preRequest;

        public static UpdateEgressProxyConfigurationAttributeRequestDefaultRulePhaseActions build(java.util.Map<String, ?> map) throws Exception {
            UpdateEgressProxyConfigurationAttributeRequestDefaultRulePhaseActions self = new UpdateEgressProxyConfigurationAttributeRequestDefaultRulePhaseActions();
            return TeaModel.build(map, self);
        }

        public UpdateEgressProxyConfigurationAttributeRequestDefaultRulePhaseActions setPostResponse(String postResponse) {
            this.postResponse = postResponse;
            return this;
        }
        public String getPostResponse() {
            return this.postResponse;
        }

        public UpdateEgressProxyConfigurationAttributeRequestDefaultRulePhaseActions setPreDns(String preDns) {
            this.preDns = preDns;
            return this;
        }
        public String getPreDns() {
            return this.preDns;
        }

        public UpdateEgressProxyConfigurationAttributeRequestDefaultRulePhaseActions setPreRequest(String preRequest) {
            this.preRequest = preRequest;
            return this;
        }
        public String getPreRequest() {
            return this.preRequest;
        }

    }

    public static class UpdateEgressProxyConfigurationAttributeRequestEgressProxyRuleGroups extends TeaModel {
        /**
         * <p>The ID of the egress proxy rule group.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>eprg-gw80bb6a95380edb****</p>
         */
        @NameInMap("EgressProxyRuleGroupId")
        public String egressProxyRuleGroupId;

        /**
         * <p>The priority of the egress proxy rule group in the egress proxy configuration. Valid values: 1 to 1000. A smaller value indicates a higher priority.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("Priority")
        public Integer priority;

        public static UpdateEgressProxyConfigurationAttributeRequestEgressProxyRuleGroups build(java.util.Map<String, ?> map) throws Exception {
            UpdateEgressProxyConfigurationAttributeRequestEgressProxyRuleGroups self = new UpdateEgressProxyConfigurationAttributeRequestEgressProxyRuleGroups();
            return TeaModel.build(map, self);
        }

        public UpdateEgressProxyConfigurationAttributeRequestEgressProxyRuleGroups setEgressProxyRuleGroupId(String egressProxyRuleGroupId) {
            this.egressProxyRuleGroupId = egressProxyRuleGroupId;
            return this;
        }
        public String getEgressProxyRuleGroupId() {
            return this.egressProxyRuleGroupId;
        }

        public UpdateEgressProxyConfigurationAttributeRequestEgressProxyRuleGroups setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

    }

}
