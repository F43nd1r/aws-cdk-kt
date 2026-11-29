package com.faendir.awscdkkt.generated.services.glue

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.glue.Database
import software.amazon.awscdk.services.glue.DatabaseProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.database(id: String, initializer: @AwsCdkDsl Database.() -> Unit = {}): Database = Database(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.database(
  id: String,
  props: DatabaseProps,
  initializer: @AwsCdkDsl Database.() -> Unit = {},
): Database = Database(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildDatabase(id: String, initializer: @AwsCdkDsl Database.Builder.() -> Unit = {}): Database = Database.Builder.create(this, id).apply(initializer).build()
