// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class ListWafTemplateRulesRequest extends TeaModel {
    /**
     * <p>The instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>esa-site-aud6ftk57ym8</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The WAF phase used to filter template rules for a specific phase.</p>
     * 
     * <strong>example:</strong>
     * <p>http_anti_scan</p>
     */
    @NameInMap("Phase")
    public String phase;

    /**
     * <p>The query parameters used to filter template rules based on conditions such as the rule type.</p>
     * 
     * <strong>example:</strong>
     * <p>http_anti_scan</p>
     */
    @NameInMap("QueryArgs")
    public ListWafTemplateRulesRequestQueryArgs queryArgs;

    /**
     * <p>The site ID. You can call the <a href="https://help.aliyun.com/document_detail/2850189.html">ListSites</a> operation to query the site ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("SiteId")
    public Long siteId;

    public static ListWafTemplateRulesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListWafTemplateRulesRequest self = new ListWafTemplateRulesRequest();
        return TeaModel.build(map, self);
    }

    public ListWafTemplateRulesRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ListWafTemplateRulesRequest setPhase(String phase) {
        this.phase = phase;
        return this;
    }
    public String getPhase() {
        return this.phase;
    }

    public ListWafTemplateRulesRequest setQueryArgs(ListWafTemplateRulesRequestQueryArgs queryArgs) {
        this.queryArgs = queryArgs;
        return this;
    }
    public ListWafTemplateRulesRequestQueryArgs getQueryArgs() {
        return this.queryArgs;
    }

    public ListWafTemplateRulesRequest setSiteId(Long siteId) {
        this.siteId = siteId;
        return this;
    }
    public Long getSiteId() {
        return this.siteId;
    }

    public static class ListWafTemplateRulesRequestQueryArgs extends TeaModel {
        /**
         * <p>The list of template types.</p>
         */
        @NameInMap("Kinds")
        public java.util.List<String> kinds;

        /**
         * <p>The rule type.</p>
         * 
         * <strong>example:</strong>
         * <p>http_directory_traversal</p>
         */
        @NameInMap("Type")
        public String type;

        public static ListWafTemplateRulesRequestQueryArgs build(java.util.Map<String, ?> map) throws Exception {
            ListWafTemplateRulesRequestQueryArgs self = new ListWafTemplateRulesRequestQueryArgs();
            return TeaModel.build(map, self);
        }

        public ListWafTemplateRulesRequestQueryArgs setKinds(java.util.List<String> kinds) {
            this.kinds = kinds;
            return this;
        }
        public java.util.List<String> getKinds() {
            return this.kinds;
        }

        public ListWafTemplateRulesRequestQueryArgs setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
