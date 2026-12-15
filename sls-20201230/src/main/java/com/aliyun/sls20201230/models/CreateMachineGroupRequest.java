// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class CreateMachineGroupRequest extends TeaModel {
    /**
     * <p>The attributes of the machine group. For more information, see the groupAttribute parameter description in the following table.</p>
     */
    @NameInMap("groupAttribute")
    public CreateMachineGroupRequestGroupAttribute groupAttribute;

    /**
     * <p>The name of the machine group. The naming rules are as follows:</p>
     * <ul>
     * <li>The name must be unique within the same project.</li>
     * <li>The name can contain only lowercase letters, digits, hyphens (-), and underscores (_).</li>
     * <li>The name must start and end with a lowercase letter or a digit.</li>
     * <li>The name must be 3 to 128 characters in length.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test-machine-group</p>
     */
    @NameInMap("groupName")
    public String groupName;

    /**
     * <p>The type of the machine group. This parameter is optional and empty by default.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;&quot;</p>
     */
    @NameInMap("groupType")
    public String groupType;

    /**
     * <p>The type of the machine identifier. Valid values:</p>
     * <ul>
     * <li>ip: IP-based machine group.</li>
     * <li>userdefined: custom identifier-based machine group.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ip</p>
     */
    @NameInMap("machineIdentifyType")
    public String machineIdentifyType;

    /**
     * <p>The identifier information of the machine group.</p>
     * <ul>
     * <li>If machineIdentifyType is set to ip, enter the IP addresses of the servers.</li>
     * <li>If machineIdentifyType is set to userdefined, enter the custom identifiers.</li>
     * </ul>
     * <p>This parameter is required.</p>
     */
    @NameInMap("machineList")
    public java.util.List<String> machineList;

    public static CreateMachineGroupRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateMachineGroupRequest self = new CreateMachineGroupRequest();
        return TeaModel.build(map, self);
    }

    public CreateMachineGroupRequest setGroupAttribute(CreateMachineGroupRequestGroupAttribute groupAttribute) {
        this.groupAttribute = groupAttribute;
        return this;
    }
    public CreateMachineGroupRequestGroupAttribute getGroupAttribute() {
        return this.groupAttribute;
    }

    public CreateMachineGroupRequest setGroupName(String groupName) {
        this.groupName = groupName;
        return this;
    }
    public String getGroupName() {
        return this.groupName;
    }

    public CreateMachineGroupRequest setGroupType(String groupType) {
        this.groupType = groupType;
        return this;
    }
    public String getGroupType() {
        return this.groupType;
    }

    public CreateMachineGroupRequest setMachineIdentifyType(String machineIdentifyType) {
        this.machineIdentifyType = machineIdentifyType;
        return this;
    }
    public String getMachineIdentifyType() {
        return this.machineIdentifyType;
    }

    public CreateMachineGroupRequest setMachineList(java.util.List<String> machineList) {
        this.machineList = machineList;
        return this;
    }
    public java.util.List<String> getMachineList() {
        return this.machineList;
    }

    public static class CreateMachineGroupRequestGroupAttribute extends TeaModel {
        /**
         * <p>The identifier of the external management system on which the machine group depends.</p>
         * 
         * <strong>example:</strong>
         * <p>testgroup</p>
         */
        @NameInMap("externalName")
        public String externalName;

        /**
         * <p>The topic of the machine group.</p>
         * 
         * <strong>example:</strong>
         * <p>testtopic</p>
         */
        @NameInMap("groupTopic")
        public String groupTopic;

        public static CreateMachineGroupRequestGroupAttribute build(java.util.Map<String, ?> map) throws Exception {
            CreateMachineGroupRequestGroupAttribute self = new CreateMachineGroupRequestGroupAttribute();
            return TeaModel.build(map, self);
        }

        public CreateMachineGroupRequestGroupAttribute setExternalName(String externalName) {
            this.externalName = externalName;
            return this;
        }
        public String getExternalName() {
            return this.externalName;
        }

        public CreateMachineGroupRequestGroupAttribute setGroupTopic(String groupTopic) {
            this.groupTopic = groupTopic;
            return this;
        }
        public String getGroupTopic() {
            return this.groupTopic;
        }

    }

}
