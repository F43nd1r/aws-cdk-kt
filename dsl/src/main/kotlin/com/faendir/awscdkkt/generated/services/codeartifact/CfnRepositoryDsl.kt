package com.faendir.awscdkkt.generated.services.codeartifact

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.codeartifact.CfnRepository
import software.amazon.awscdk.services.codeartifact.CfnRepositoryProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnRepository(
  id: String,
  props: CfnRepositoryProps,
  initializer: @AwsCdkDsl CfnRepository.() -> Unit = {},
): CfnRepository = CfnRepository(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnRepository(id: String, initializer: @AwsCdkDsl CfnRepository.Builder.() -> Unit = {}): CfnRepository = CfnRepository.Builder.create(this, id).apply(initializer).build()
