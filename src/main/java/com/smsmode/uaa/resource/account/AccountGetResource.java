/**
 * <p>Copyright (C) Calade Technologies, Inc - All Rights Reserved Unauthorized copying of this
 * file, via any medium is strictly prohibited Proprietary and confidential
 */
package com.smsmode.uaa.resource.account;

import com.smsmode.uaa.enumeration.AccountTypeEnum;
import lombok.Data;

/**
 * TODO: add your documentation
 *
 * @author hamzahabchi (contact: hamza.habchi@messaging-technologies.com)
 * <p>Created 12 Jul 2025</p>
 */
@Data
public class AccountGetResource {
    private String name;
    private AccountTypeEnum type;
    private SubscriptionGetResource subscription;
}
