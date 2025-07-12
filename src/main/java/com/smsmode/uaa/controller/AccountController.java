/**
 * <p>Copyright (C) Calade Technologies, Inc - All Rights Reserved Unauthorized copying of this
 * file, via any medium is strictly prohibited Proprietary and confidential
 */
package com.smsmode.uaa.controller;

import com.smsmode.uaa.resource.account.AccountGetResource;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * TODO: add your documentation
 *
 * @author hamzahabchi (contact: hamza.habchi@messaging-technologies.com)
 * <p>Created 12 Jul 2025</p>
 */
@RequestMapping("/accounts")
public interface AccountController {

    @PostMapping
    @PreAuthorize("hasAnyRole('ROOT')")
    ResponseEntity<AccountGetResource> postAccount(@RequestBody AccountPostResource accountPostResource);
}
