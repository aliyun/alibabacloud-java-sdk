// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ddosbgp20180720.models;

import com.aliyun.tea.*;

public class AddRdMemberListRequest extends TeaModel {
    /**
     * <p>The list of member accounts.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("MemberList")
    public java.util.List<AddRdMemberListRequestMemberList> memberList;

    public static AddRdMemberListRequest build(java.util.Map<String, ?> map) throws Exception {
        AddRdMemberListRequest self = new AddRdMemberListRequest();
        return TeaModel.build(map, self);
    }

    public AddRdMemberListRequest setMemberList(java.util.List<AddRdMemberListRequestMemberList> memberList) {
        this.memberList = memberList;
        return this;
    }
    public java.util.List<AddRdMemberListRequestMemberList> getMemberList() {
        return this.memberList;
    }

    public static class AddRdMemberListRequestMemberList extends TeaModel {
        /**
         * <p>The ID of the member account. The account must have been added to the member tree of the current resource directory. You can call the ListAccounts API of Resource Manager to query the Uids of available member accounts.</p>
         * 
         * <strong>example:</strong>
         * <p>19510843762****</p>
         */
        @NameInMap("Uid")
        public String uid;

        public static AddRdMemberListRequestMemberList build(java.util.Map<String, ?> map) throws Exception {
            AddRdMemberListRequestMemberList self = new AddRdMemberListRequestMemberList();
            return TeaModel.build(map, self);
        }

        public AddRdMemberListRequestMemberList setUid(String uid) {
            this.uid = uid;
            return this;
        }
        public String getUid() {
            return this.uid;
        }

    }

}
