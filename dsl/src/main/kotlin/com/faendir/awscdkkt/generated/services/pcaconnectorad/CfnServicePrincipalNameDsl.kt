package com.faendir.awscdkkt.generated.services.pcaconnectorad

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.pcaconnectorad.CfnServicePrincipalName
import software.amazon.awscdk.services.pcaconnectorad.CfnServicePrincipalNameProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnServicePrincipalName(
  id: String,
  props: CfnServicePrincipalNameProps,
  initializer: @AwsCdkDsl CfnServicePrincipalName.() -> Unit = {},
): CfnServicePrincipalName = CfnServicePrincipalName(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnServicePrincipalName(id: String, initializer: @AwsCdkDsl CfnServicePrincipalName.Builder.() -> Unit = {}): CfnServicePrincipalName = CfnServicePrincipalName.Builder.create(this, id).apply(initializer).build()
