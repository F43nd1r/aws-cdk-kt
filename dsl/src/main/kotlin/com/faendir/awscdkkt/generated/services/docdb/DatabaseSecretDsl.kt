package com.faendir.awscdkkt.generated.services.docdb

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.docdb.DatabaseSecret
import software.amazon.awscdk.services.docdb.DatabaseSecretProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.databaseSecret(
  id: String,
  props: DatabaseSecretProps,
  initializer: @AwsCdkDsl DatabaseSecret.() -> Unit = {},
): DatabaseSecret = DatabaseSecret(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildDatabaseSecret(id: String, initializer: @AwsCdkDsl DatabaseSecret.Builder.() -> Unit = {}): DatabaseSecret = DatabaseSecret.Builder.create(this, id).apply(initializer).build()
